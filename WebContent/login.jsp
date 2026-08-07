<!DOCTYPE html>
<html lang="en">
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
        <title>Getac Online Service Center</title>
        <meta name="keywords" content="getac  rma service customer tech faq online driver software hardware computer laptop rugged" />
        <meta name="description" content="Getac Online Service Center assists customers with  their service orders, return material authorizations, etc. A registered customer can browse their account and view all invoices and product serial numbers.  Customers can request RMA (Return Merchandize Authorization) numbers online; check shipping or repair status and manage product service history."/>
        <style>
            html, body {
                width: 100%;
                height: 100%;
                margin: 0;
                padding: 0;
                overflow: hidden;
            }
            .page-shell {
                height: 100%;
                display: flex;
                flex-direction: column;
            }
            .top-area {
                height: 80px;
                flex: 0 0 80px;
            }
            .content-area {
                flex: 1 1 auto;
                min-height: 0;
            }
            .frame {
                width: 100%;
                height: 100%;
                border: 0;
                display: block;
            }
        </style>
    </head>
    <body>
        <div class="page-shell">
            <div class="top-area">
                <div class="frame" role="region" aria-label="Getac Online Service Center">
                    <%@ include file="/top.jsp" %>
                </div>
            </div>
            <div class="content-area">
                <div class="frame" role="region" aria-label="Getac Content">
                    <%@ include file="/content.jsp" %>
                </div>
            </div>
        </div>
    </body>
</html>
