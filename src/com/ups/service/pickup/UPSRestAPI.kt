package com.ups.service.pickup

import com.mitac.utils.ConfigSet
import com.mitac.utils.JSONUtil
import com.mitac.utils.NullTranslator.avoidNull
import com.mitac.utils.WebUtil
import org.json.JSONObject
import org.apache.commons.lang3.StringUtils


class UPSRestAPI {
    private val config = ConfigSet()
    private val clientId = config.getConfig("UPS_REST_CLIENT_ID") // "BrfRT1FDqZmsFBwSWJEOz4qpEaNGPavfNvKfTbIuRQAFxtqZ"
    private val secret = config.getConfig("UPS_REST_SECRET") //"fw5FPxOhjxI36O2igXUGhtwvUSGdKrJNe9VA9nIj5PlMG5oQsc8idvUx3fYfUu7E"
    private val upsHost = "https://"+ if (ConfigSet.IS_LIVE_SERVER) config.getConfig("UPS_LIVE_HOST") else config.getConfig(
        "UPS_TEST_HOST"
    )
    fun getToken( ): String? {
        val pathname = "/security/v1/oauth/token"
        val url = upsHost + pathname


        //get token
        val items: MutableMap<String, String> = HashMap()
        items["grant_type"] = "client_credentials"
        val headers: Map<String, String> = HashMap()
        val statusCode = WebUtil.postHttpRequest(url, headers, items, clientId, secret)
        println( "$statusCode:" + items["RESULT"])
        return if(statusCode==200){
            val jsonStr = items["RESULT"]
            val json = JSONObject(jsonStr)
            json.getString("access_token")
        }
        else{
            ""
        }
    }

    fun ship(shipData: UPSCollectService, token: String): UPSPickupRESTResponse {
        val url = "${this.upsHost}/api/shipments/$UPS_VERSION/ship"

        val headers: MutableMap<String, String> = HashMap()
        headers["Content-Type"] = "application/json"
        headers["transId"] = "string"
        headers["transactionSrc"] = "testing"
        headers["Authorization"] = "Bearer $token"
        JSONUtil.escapeDoubleQuote(shipData)
        val jsonStr = this.shipReqJSONStr(shipData)
        val result: MutableMap<String,String>  = HashMap()
        val statusCode = WebUtil.postHttpRequest(url, headers, jsonStr, "application/json", result)



        println("status code = $statusCode")
        if(statusCode!=200){
            // print result
            println("result=${result.toString()}")
        }
        val body = result["RESULT"]
        val jsonObj = JSONObject(body ?: "{}")
        val respDescription = avoidNull(JSONUtil.findItemValue(jsonObj, "ShipmentResponse.Response.ResponseStatus.Description"))
        val upsReturnResponse = UPSPickupRESTResponse()
        upsReturnResponse.status = StringUtils.upperCase(respDescription)
        upsReturnResponse.request = jsonStr
        if(respDescription.equals("Success", true)) {
            upsReturnResponse.trackingNumber = avoidNull( JSONUtil.findItemValue(jsonObj, "ShipmentResponse.ShipmentResults.ShipmentIdentificationNumber"))
        }
        upsReturnResponse.response = body
        return upsReturnResponse
    }

    private fun processAddress(line1: String, line2: String?): String {
        return if(StringUtils.isNotEmpty(line2))
            """ "$line1",
                    "$line2" """
        else
            """ "$line1" """
    }
    private fun shipReqJSONStr(shipData: UPSCollectService): String {
        val shipperAddr = processAddress(shipData.shipperAddrLine1, shipData.shipperAddrLine2)
        val shipToAddr = processAddress(shipData.shipToAddrLine1, shipData.shipToAddrLine2)
        val shipFromAddr = processAddress(shipData.shipFromAddrLine1, shipData.shipFromAddrLine2)
        return """{
    "ShipmentRequest": {
        "Request": {
            "SubVersion": "$UPS_VERSION",
            "RequestOption": "nonvalidate",
            "TransactionReference": {
                "CustomerContext": "REST GUK Client"
            }
        },
        "Shipment": {
            "Description": "Faulty ${shipData.shipCategory}",
            "ReturnService": {
                "Code": "${shipData.returnServiceCode}"
            },
            "Shipper": {
                "Name": "${shipData.shipperName}",
                "AttentionName": "${shipData.shipperAttentionName}",
                
                "Phone": {
                    "Number": "${shipData.shipperTel}"
                },
                "ShipperNumber": "${shipData.shipperNumber}",
                
                "Address": {
                    "AddressLine": [
                        $shipperAddr
                    ],
                    "City": "${shipData.shipperCity}",
                    
                    "PostalCode": "${shipData.shipperPostalCode}",
                    "CountryCode": "${shipData.shipperCountryCode}"
                }
            },
            "ShipTo": {
                "Name": "${shipData.shipToName}",
                "AttentionName": "${shipData.shipToAttentionName}",
                "Phone": {
                    "Number": "${shipData.shipToTel}"
                },
                "Address": {
                    "AddressLine": [
                        $shipToAddr
                    ],
                    "City": "${shipData.shipToCity}",
                    
                    "PostalCode": "${shipData.shipToPostalCode}",
                    "CountryCode": "${shipData.shipToCountryCode}"
                }
            },
            "ShipFrom": {
                "Name": "${shipData.shipFromName}",
                "AttentionName": "${shipData.shipFromAttentionName}",
                "Phone": {
                    "Number": "${shipData.shipFromTel}"
                },
                "Address": {
                    "AddressLine": [
                        $shipFromAddr
                    ],
                    "City": "${shipData.shipFromCity}",
                    "PostalCode": "${shipData.shipFromPostalCode}",
                    "CountryCode": "${shipData.shipFromCountryCode}"
                }
            },
            "PaymentInformation": {
                "ShipmentCharge": {
                    "Type": "${shipData.paymentType}",
                    "BillShipper": {
                        "AccountNumber": "${shipData.shipperNumber}"
                    }
                }
            },
            "ReferenceNumber":[ 
                {"Value": "${shipData.referenceNumber}"}
            ],
            "Service": {
                "Code": "${shipData.serviceCode}"
            },
            "Package": {
                "Description": "${shipData.shipCategory} Getac ${shipData.referenceNumber}",
                "Packaging": {
                    "Code": "${shipData.packingCode}"
                },
                "PackageWeight": {
                    "UnitOfMeasurement": {
                        "Code": "${shipData.MeasurementCode}" 
                    },
                    "Weight": "${shipData.weight}"
                }
            }
        },
        "LabelSpecification": {
            "LabelImageFormat": {
                "Code": "GIF",
                "Description": "GIF"
            },
            "HTTPUserAgent": "Mozilla/4.5"
        }
    }
}""".trimIndent()
    }

    companion object {
        const val UPS_VERSION = "v1801"
    }
}