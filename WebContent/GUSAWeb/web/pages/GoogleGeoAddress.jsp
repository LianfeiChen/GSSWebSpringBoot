
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>

<body class="fix-sidebar">
	<%@ include file="/Header/GoogleGeoHeader.jsp"%>

	<script type="text/javascript">
	
	    
	
		var iCheckPtr=0;
		var checkPos=0;
		function validateAddressCallback(isValid, newAddress) {
			if (!isValid) {
				//alert("Address is invalid, please check it!");
				if(checkPos==0){
					checkPos++;
				}
				else{
					$('#result').append("Invalid Address:"+aAddress[iCheckPtr]+"<br>");
					iCheckPtr+=3;
				}
// 				return;
			} else {
				//check if form validates
				//$('#m3340CreateRMAForm').submit();
				iCheckPtr+=3;
			}
			
			if(iCheckPtr<aAddress.length)
				checkAddresses();
			else
				$('#btnStart').prop('disabled',false);
		}
		function validateOneAddressCallback(isValid, newAddress) {
			if (!isValid) {
				alert("Address is invalid, please check it!");
				 
				return;
			} else {
				//check if form validates
				//$('#m3340CreateRMAForm').submit();
				alert(newAddress);
			}
			
		}
		
		//call ajax to validate address
		function validateAddress() {
			
			//check if form validates
			
			//var currentAddress = $( "#address1").val() ;
			//validAddressByGeo(currentAddress, validateOneAddressCallback);
			var widget=new GeoAddressWidget('shiptoCompanyName','shiptoAddr1','shiptoAddr2','shiptocity','shiptoState','shiptozip','shiptocountry');
			widget.validatePostalCode(validateOneAddressCallback);			

		}
		
		
		var aAddress = ["Queen Alexandra Hospital,Southwick Hill Road,Cosham, PO6 3LY,UK", "Portsmouth Hospitals NHS Trust", "R1707A00970",
			"Glazewing House,Station Rd,West Dereham,Norfolk PE33 9RR,UK", "Glazewing Ltd", "R1707A01763",
			"Herts Fire & Rescue Service,Old London Road,Hertford, SG13 7LD,UK", "Herts Fire & Rescue Service", "R1711A11895",
			"Papworth Hospital NHS Trust,Papworth Hall, Papworth Everard,Cambridge, CB23 3RE,UK", "Papworth Hospital NHS Trust", "R1708C03516",
			"Barry Kerr, C4I GSS,RAF Coningsby, Coningsby,Lincoln,Lincolnshire LN44SY,UK", "Fujitsu Services", "R1709A05518",
			"Justine Meggatt, C4I, GSS,RBuilding 505, RAF Lossiemouth,Moray,Morayshire IV31 6SD,UK", "Fujitsu Services", "R1711A11027",
			"Ian M. Cheyne Building, Glen Test Facility,Wellbank,Peterhead, AB42 3GL,UK", "Score Systems Limited", "R1708A03752",
			"Appley House, ,Applet Bridge,Wigan, WN6 9EL,UK", "John Maguire and Son", "R1706A99174",
			"East Midlands Ambulance Service Nottinghamshire Divisional Head Quarters,Beechdale Road,Nottingham,Nottingham NG8 3LL,UK", "East Midlands Ambulance Service", "R1706A98625",
			"Winterhalter House, Roebuck Way,Knowlhill,Milton Keynes,Buckinghamshire MK5 8WH,UK", "Winterhalter Ltd", "R1706C97874",
			"unit 2 Taffs Fall road,taffs fall trade est,pontypridd, CF375TF,UK", "PHOENIX HIRE & SALES LTD", "R1707C01284",
			"Market House, Hopkinson Way,West Portway Ind Est,Andover, SP10 3ZE,UK", "Cooper Foods", "R1707A02279",
			"East Road,,Kirkwall, KW15 1LX,UK", "Orkney College", "R1708A02620",
			"Units 3 - 7, 142,The Matchworks 142,Liverpool, L19 2PH,UK", "AMEY - Transactional Centre of Excellence", "R1707B01291",
			"Unit 6, Energy House,Attwood Road,Burntwood, WS7 3GJ,UK", "Veriserv Limited", "R1710A08322",
			"Nursteed Road,,Devizes, SN10 3EA.,UK", "T H White", "R1711A09666",
			"Univeristy Road,Archeology Building ,Leicester,Leicestershire LE1 7RH,UK", "Univeristy Of Leicester", "R1711A09738",
			"Fire and Police Headquarters,Deepdale Lane,Nettleham,Lincolnshire LN2 2LT,UK", "Lincolnshire Fire and Rescue", "R1707A01179",
			"IT Tech Support,Dinerth Road, Rhos on Sea,Colwyn Bay, LL28 4UL,UK", "Conwy County Borough Council", "R1706A99550",
			"Units 3 - 7, 142,Matchworks, Speke rd,Liverpool,Merseyside L19 2PH,UK", "AMEY", "R1706A98989",
			"East Midlands Ambulance Service Nottinghamshire Divisional Head Quarters,Beechdale Road,Nottingham, NG8 3LL,UK", "East Midlands Ambulance Service", "R1711C11025",
			"The Oracle Building, Blythe Valley Business Park,Blythe Valley, Shirley,Solihull, B90 8AD,UK", "Safe Patients Group", "R1706A97966",
			"Mitac House,, Nedge Hill,Nedge Hill,Telford, TF3 3AH,UK", "Getac UK Ltd", "R1704A2864",
			"Gate 8, 48 MXG/MXQP,Bldg 1212 Rm G15,Brandon, IP27 9PN,UK", "US Air Force", "R1706A98987",
			"Roebuck Way ,Knowlhill,Milton Keynes,Buckinghamshire MK5 8WH,UK", "Winterhalter", "R1709A06731",
			"Government Buildings,Dinerth Road, Rhos-On-Sea,Conwy, LL28 4UL,UK", "IT Technical Support", "R1710A08319",
			"Queen Alexandra House,Cargo Road,Cardiff, CF10 4LY,UK", "Associated British Ports", "R1709A05701",
			"MINI Plant Oxford,Cowley, Oxford,OX4 6NL,Oxfordshire , OX4 6NL,UK", "MINI Plant Oxford", "R1711A12089",
			"Government Buildings,Dinerth Road, Rhos on Sea,Colwyn Bay, LL28 4UL,UK", "IT Tech Support", "R1706A00359",
			"Marine Building,1 Queen Anne Place,Plymouth, PL4 0FB,UK", "Pantaenius UK ltd", "R1705A94793",
			"Quarnmill House,Stores Road,Derby, WA7 3EH,UK", "BALFOUR BEATTY RAIL", "R1706C99640",
			"Peninsula House,Rydon Lane,Exeter, EX2 7HR,UK", "South West Water", "R1705A95234",
			"Fire and Police Headquarters,Deepdale Lane,Nettleham, LN2 2LT,UK", "Lincolnshire Fire and Rescue", "R1710A08117",
			"Logic House,Allenbrook Road,Carlisle, CA12UT,UK", "Logic Business Systems", "R1709A06642",
			"fairfield garage,arterial road,essex, ss9 4xx,UK", "Fairfield bmw", "R1710A09152",
			"Roebuck Way ,Knowlhill,Milton Keynes ,Buckinghamshire MK5 8WH,UK", "Winterhalter", "R1708A04086",
			"langley park,,chippenham, ,UK", "Siemens Rail Automation", "R1710A07398",
			"Barry Kerr, C4I, GSS,RAF Coningsby, Coningsby,Lincoln,Lincolnshire LN44SY,UK", "Fujitsu Services", "R1711A09731",
			"Barry Kerr, C4I, GSS,RAF Coningsby, Conningsby,Lincoln,Lincolnshire LN44SY,UK", "Fujitsu Services", "R1711A09733",
			"Justine Meggatt, C4I,GSS,RAF Lossiemouth, Lossiemouthy,Moray,Morayshire IV316SD,UK", "Fujitsu Services", "R1709A05729",
			"Transactional Centre of Excellence,Units 3 - 7, 142| The Matchworks 142| Speke Rd,Liverpool, L19 2PH,UK", "AMEY", "R1709A06053",
			"Brunel Court,Waterwells,Gloucester, GL2 2AL,UK", "SECURE SYSTEMS & TECHNOLOGIES LTD", "R1705A95508",
			"Units 2 & 3 First Floor, Wadhurst Business Park,Faircrouch Lane,Wadhurst, TN5 6PT,UK", "Ultima Computers Ltd", "R1704A94688",
			"Barry Kerr, C4I, GSS,RAF Coningsby,Coningsby, Lincoln,Lincolnshire LN44SY,UK", "Fujitsu", "R1707A01455",
			"County Hall,,Northallerton, DL78AD,UK", "NYCC", "R1708A03070",
			"Air Force US Europe Gate 8, 48 MXG/MXQP,Building 1212 Rm G15,BRANDON, IP27 9PN,UK", "USAF", "R1707A02289",
			"Justine Meggatt C4I,GSS,RAF Lossiemouth,,Lossiemouth, Moray,Morayshire IV316SD,UK", "Fujitsu Services", "R1707A00811",
			"Justine Meggatt,C4I, GSS,RAF Lossiemouth, Lossiemouth,Moray,Morayshire IV316SD,UK", "Fujitsu Services", "R1709A05554",
			"Barry Kerr GSS, C4I,RAF Coningsby, Coningsby,Lincoln,Lincolnshire LN44SI,UK", "Fujitsu Services", "R1708A04304",
			"Justine Meggatt, C4I GSS,RAF Lossiemouth, Lossiemouth,Moray,Morayshire IV316SD,UK", "Fujitsu Services", "R1709A05241",
			"Bodlondeb,,Conwy ,North Wales LL32 8DU,UK", "Conwy Council", "R1709A06546",
			"Hockerhill Farm,Kiddemore Green Road,Brewood, ST199BQ,UK", "DA TIPTON", "R1704B3408",
			"Old London Road,,Hertford,Hertfordshire SG13 7LD,UK", "Digital Services, Herts Fire and Rescue Services", "R1706A98513",
			"Quadrant House,Celtic Springs,Newport, NP10 8QS,UK", "Airbus", "R1703A1730",
			"Winterhalter House,Roebuck Way,Milton Keynes, MK5 8WH,UK", "Winterhalter Ltd", "R1706A97674",
			"Building W439D,Warton Aerodrome,Preston, PR4 1AX,UK", "BAE Systems", "R1711A11076",
			"Quarnmill House,Stores Road,Derby, DE21 4XF,UK", "BALFOUR BEATTY", "R1706C99639",
			"Unit 1 Twyford Court,Rotherwas Industrial Estate,Hereford,Herefordshire HR1 4LB,UK", "C4i Systems", "R1708A03526",
			"Hampshire International Business Park,Lime Tree Way,Basingstoke, RG24 8GQ,UK", "Ci Distribution", "R1708A03537",
			"Unit 1 Twyford Court,Rotherwas Industrial Estate,Hereford,Herefordshire HR2 6JR,UK", "C4i Systems", "R1708A03576",
			"GovernmentBuildings,DinerthRoad, RhosonSea,ColwynBay, LL284UL,UK", "IT Tech Support", "R1708A03631",
			"Roebuck Way,Knowlhill,Milton Keynes, MK5 8WH,UK", "Winterhalter", "R1708A03677",
			"Lester Road,Little Hulton,Salford, m38 0pt,UK", "Kenny Waste Management", "R1709A05216",
			"Winterhalter House,Roebuck Way,Milton Keynes,Buckinghamshire MK5 8WH,UK", "WINTERHALTER", "R1706C00427",
			"telford drive,,Newark, NG236TS,UK", "the barcode warehouse", "R1711A11228",
			"The Old Stables,Calcroft Lane,Clanfield,Oxfordshire OX18 2PB,UK", "My Calibrations", "R1711A11830",
			"Boatmere Farm,Gedney Drove End,near Spalding,Lincolnshire PE12 9PA,UK", "Loveden Estates", "R1710A08856",
			"Limewood,,Leeds, LS14 1NG ,UK", "Npower", "R1711A09716",
			"Unit 7 Concord Farm,School Road,Rayne, CM77 6SP,UK", "Manbat ltd t/a Ecobat Battery Technologies", "R1705A97597",
			"Endeavour House, Coopers End Road,Stansted,Essex, CM24 1SJ,UK", "Grosvenor Technology", "R1707A01337",
			"Gate 8, 48 MXG/MXQP,Building 1212 Rm G15,Brandon, IP27 9PN,UK", "USAF", "R1711A11453",
			"Barry Kerr, GSS, C4I,RAF Coningsby,Coningsby, Lincoln,Lincolnshire LN44SY,UK", "Fujitsu Services", "R1710A08116",
			"Derwent House, RTC Business Park,London Road,Derby, DE24 8UP,UK", "Sperry Rail", "R1707C02472",
			"Plot 5 Recycling Centre,Horton Road,Stanwell, TW19 6AF,UK", "Camo Ltd", "R1709A07011",
			"Poundbury,Peverell Avenue West - Area Office,Dorset, DT1 3SU,UK", "Wiltshire Fire & Rescue Service", "R1711A11097",
			"Roebuck Way,Knowlhill,Milton Keynes,Buckinghamshire MK5 8WH,UK", "Winterhalter", "U1709A06183",
			"Raven House,Askew Road,Gateshead, NE82TD,UK", "Network Rail", "R1710A08830",
			"Cottis House,,Rochford, SS4 1bb,UK", "met systems ltd", "R1705A95130",
			"Quadrant House,Celtic Springs,Coedkernew,Newport NP10 8FZ,UK", "Airbus DS Ltd", "R1706A98663",
			"Barry Kerr, C4I GSS,RAF Conningsby,Coningsby, Lincoln,Lincolnshire LN44SY,UK", "Fujitsu Services", "R1705A97589",
			"Quadrant House,Celtic Springs,Newport, NP10 8FZ,UK", "Airbus Defence & Space Ltd", "R1707A01297",
			"South Staffordshire PLC,Green Lane,Walsall, WS2 7PD,UK", "South Staffordshire", "R1710A08334",
			"Electronics Department (Ambulance Station),Pallion West Industrial Estate,Sunderland, SR4 6SJ,UK", "North East Ambulance Service", "R1711C11159",
			"Government Buildings,Dinerth Road,Rhos-On-Sea,Conwy LL28 4UL,UK", "Technical Support Department", "R1709C05178",
			"Quarnmill house,Stores Road,Derby,Derbyshire DE21 4XF,UK", "Balfour Beatty Rail Ltd (Derby)", "R1711A11410",
			"Glyn Rhonwy,Llanberis,Caernarfon,Gwynedd LL55 4EL,UK", "Siemens Healthcare Diagnostics LTD", "R1710A07725",
			"Getac (UK) Ltd,Mitac House, Nedge Hill,Telford, TF3 3AH,UK", "Getac (UK) Ltd", "U1710A08093",
			"Justine Meggatt, C4I,GSS,RAF Lossiemouth,Building 805`,Moray,Morayshire IV316SD,UK", "Fujitsu Services", "R1710A07724",
			"Sefter House Farm,Pagham Road,Bognor Regis, PO21 3PX,UK", "Barfoots of Botley", "R1708C05159",
			"Bodlondeb,,Conwy,North Wales LL32 8DU,UK", "Conwy Council", "R1709C06545"];
		
		function checkAddresses(){
			//for(iPtr=0;iPtr<aAddress.length/3;iPtr++){
				var currentAddress = aAddress[iCheckPtr];
				if(checkPos!=0)
					currentAddress = aAddress[iCheckPtr+1]+","+currentAddress;
				$('#btnStart').prop('disabled',true);
				validAddressByGeo(currentAddress, validateAddressCallback);
			//}
		}
	</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">



		<!-- page content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title">Create ${m3340CreateRMAForm.funcId!='M3341'?'RMA':'Upgrade'}</h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html">Home</a></li>
							<li class="active">Create ${m3340CreateRMAForm.funcId!='M3341'?'RMA':'Upgrade'}</li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
				<!-- .row -->
				<div class="row">
					<div class="col-sm-12">
						<div class="white-box">
							<div id="exampleValidator" class="wizard">

								<html:form action="/m3340CreateRMAAction.do" styleId="m3340CreateRMAForm" styleClass="form-horizontal"
									method="post">
									<div class="wizard-content">
										<div class="wizard-pane active" role="tabpanel">
											<div class="form-group">
												<div class="col-md-8">
													<h3 class="box-title m-b-0">Shipping Address</h3>
													<p class="text-muted m-b-30 font-13">
														Please fill out all of the Shipping information.
														<code>* must required</code>
													</p>
													<div id="divMessage" class="text-danger"></div>
													<div class="row">
														<div class="col-sm-12 col-xs-12">

															<div class="form-group">
																<label>*Shipping Address Line </label>
																<html:text property="address1" styleId="address1" maxlength="200"
																	styleClass="validate[required] form-control" />
																	
																	
																<input type="text" name="shiptocity" tabindex="11" value="" id="shiptocity" class="fieldinput2 validate[required]" style="margin: 0px; padding: 5px; box-sizing: border-box; border-style: solid; border-width: 1px; display: inline-block; color: rgb(143, 143, 143); float: left; font-size: 13px; font-weight: bold; width: 200px; outline: none;" />
																<input type="text" name="shiptozip" tabindex="14" value="" id="shiptozip" class="fieldinput2 validate[required]" style="margin: 0px; padding: 5px; box-sizing: border-box; border-style: solid; border-width: 1px; display: inline-block; color: rgb(143, 143, 143); float: left; font-size: 13px; font-weight: bold; width: 200px; outline: none;" />
																<input type="text" name="shiptocountry" id="shiptocountry"/> 
																	
															</div>


															<div class="wizard-buttons">
																<a role="button" class="wizard-next" onclick="validateAddress()">Validate</a>
																
																<a role="button" id="btnStart" class="wizard-next" onclick="checkAddresses()">Start</a>
															</div>
														</div>
													</div>
												</div>
											</div>
										</div>





									</div>
									<html:hidden property="funcId" styleId="funcId" />
									<html:hidden property="method" styleId="method" />
									<html:hidden property="formEncode" styleId="formEncode" />
									<html:hidden property="shipAddressId" styleId="shipAddressId" />
								</html:form>
							</div>
							<div id="result">
							</div>
						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center">Copyright &copy; Getac Inc. All rights reserved. </footer>
		</div>
	</div>

</body>
</html>