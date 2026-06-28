<%@ include file="/Header/TagHeader.jsp"%>
	<html>
	<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>


		<body class="fix-sidebar">

			<!-- Preloader -->


			<div class="preloader">
				<div class="cssload-speeding-wheel"></div>
			</div>
			<div id="wrapper">

				<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
					<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>

						<link rel="stylesheet" href="../css/main.css" type="text/css">
						<script type="text/javascript" src="../js/faq.js"></script>
						<!-- page content -->
						<div id="page-wrapper">

							<div class="container-fluid faq">

								<div class="rsrc-post-content post-188 page type-page status-publish hentry">
									<header>
										<h1 class="entry-title page-header">Tech Support FAQ</h1>
										<time class="posted-on published" datetime="2016-11-16"></time>
									</header>


									<!--form action="">
									<div class="faq-search-box-container">
										<input type="submit" value="Find" class="faq-serial-search-button"></input>
										<div class="faq-search-container">
											<input type="text" class="faq-serial-box" placeholder="Search by Serial Number" style="width: 100%;"></input>
										</div>
									</div>
								</form-->

								<br>

								
									<div class="faq-search-box-container faq-search-container">
										<input type="text" placeholder="Search FAQ" id="searchBox" class="faq-search-box" type="text" />
									</div>

									<h3 id="KRACKFaq" class="faq-term-title faq-term-handheld">Attention:</h3>

									<div class="faq-wrap">
										<div class="faq-title faq-closed">
											Getac's Statement Speculative Execution and Indirect Branch Prediction Side Channel Analysis Method
										</div>
										<div class="faq-content faq-closed" style="display: none;">

											<p>
												<a href="https://rma.getac.com/WEB/GUSAWeb/web/pages/docs/MCU_Issue_20180104_20180109.pdf">See Attached PDF</a>
											</p>
											<p>
												<strong>Analysis Method</strong>
											</p>
											<p>NOTICE: Getac is urgently working on qualifying and applying the fixes provided by Intel/ Microsoft on supported
												systems. Please continue to refer to Getac website to identify fixes as they are posted for your systems.</p>
											<p style="color:red;">Release Date: Jan 10, 2018
												<br> Last Updated: Jan 10, 2018</p>
											<p>
												<strong>Source: Intel / Microsoft</strong>
											</p>
											<p>
												<strong>Summary:</strong>
											</p>
											<p>Intel/Microsoft published Systems with microprocessors utilizing speculative execution and indirect branch prediction
												may allow unauthorized disclosure of information to an attacker with local user access via a side-channel analysis.</p>
											<p>Details, please refer to Intel and Microsoft site.</p>
											<p>
												<a href="https://security-center.intel.com/advisory.aspx?intelid=INTEL-SA-00088&languageid=en-fr">Intel site: Speculative Execution and Indirect Branch Prediction Side Channel Analysis Method
												</a>
											</p>
											<p>
												<a href="https://portal.msrc.microsoft.com/en-US/security-guidance/advisory/ADV180002">Microsoft site: ADV180002 | Guidance to mitigate speculative execution side-channel vulnerabilities
												</a>
											</p>
											<p>Recommend:</p>
											<p>1. Update the latest Microsoft KB or through January 2018 Windows security update.</p>
											<p>
												<a href="https://portal.msrc.microsoft.com/en-US/security-guidance/advisory/ADV180002">Microsoft site: ADV180002 | Guidance to mitigate speculative execution side-channel vulnerabilities
												</a>
											</p>
											</p>2. Update the latest BIOS w/ updated Microcode. Please check the affected products in this
											<a href="https://rma.getac.com/WEB/GUSAWeb/web/pages/docs/MCU_Issue_20180104_20180109.pdf">Attached PDF</a>
											</p>

										</div>
									</div>

									<div class="faq-wrap">
										<div class="faq-title faq-closed">
											KRACK Wi-Fi Security Threat on Getac F110 - More Information
										</div>
										<div class="faq-content faq-closed" style="display: none;">

											<p>
												Microsoft had preemptively included a patch for Windows 7, 8, 8.1, and 10 in the October 10th &quot;patch Tuesday&quot; releases.
												Please make sure all of your units have received the October 10th patches:
											</p>
											<p>
												<a href='https://portal.msrc.microsoft.com/en-US/security-guidance/advisory/CVE-2017-13080'>
													https://portal.msrc.microsoft.com/en-US/security-guidance/advisory/CVE-2017-13080</a>
											</p>
											<p>
												Intel's response is two-fold as the issue affects their Windows drivers as well as pre-OS connections through vPro/Management
												Engine/Out-of-band Management. They have already released updated Windows drivers here:
											</p>
											<p>
												<a href="https://security-center.intel.com/advisory.aspx?intelid=INTEL-SA-00101&languageid=en-fr">
													https://security-center.intel.com/advisory.aspx?intelid=INTEL-SA-00101&amp;languageid=en-fr</a>
											</p>
											<p>
												The F110G1 uses the 7260-AC chipset
												<br> The F110G2 uses the 7265-AC chipset
												<br> The F110G3 uses the 8260-AC chipset
												<br>
											</p>
											<p>
												We are actively testing these new drivers for officially releasing on our website, but you can download the official releases
												from Intel directly.
											</p>
											<p>
												For the vPro/Management Engine/Out-of-band Management piece, Intel will be releasing a firmware update for each CPU generation
												between 10/26-11/6. We will release a firmware update tool for our models within three weeks of receiving the
												new firmware from Intel. We will have a better timeline once we receive the update from Intel. If your models
												do not include vPro/Management Engine/Out-of-band Management this fix will not be relevant to you. If your models
												do include vPro, you can disable the functionality at the BIOS level until the patch is released.
											</p>

										</div>
									</div>

									<h3 class="faq-term-title faq-term-handheld">Handheld (PS535, PS236, PS336)</h3>

									<div class="faq-wrap">
										<div class="faq-title faq-closed">
											Q: I cannot get the hand held to connect with Windows 10, is it compatible with this OS?
										</div>
										<div class="faq-content faq-closed" style="display: none;">

											A: Yes it is. First you need to download Mobile Device center and then the device will connect.

										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: Is there something that can be done if the unit freezes before loading the OS every time?
										</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: You can do a clean boot on the unit. (Reference the user manual) This will wipe the data on the unit but sometimes will
												allow the unit to refresh and continue working. If the clean boot does not correct the issue then it will need
												to go in for repair.
											</p>
											<p>
												Topics for Tablet/Notebook (T800, F110, RX10, V100, V200, V110, B300, S400, S410, X500)

											</p>
										</div>
									</div>

									<h3 class="faq-term-title faq-term-gps">GPS</h3>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: How accurate is the GPS?</div>
										<div class="faq-content faq-closed" style="display: none;">

											A: Our GPS is accurate to 3 meters.

										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: How do I test to see if the GPS is working correctly?</div>
										<div class="faq-content faq-closed" style="display: none;">

											A: Go to the GPS tab of G-Manager and click Start. This will scan through all COM Ports and find the GPS, Show you the BAUD
											Rate, how many satellites it finds, your signal quality, if it acquires location.

										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: The GPS works correctly while off the dock but cannot get signal while on the dock. Is there a setting we are
											missing?
										</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: First question is, are you using external antenna? If you're not then follow these steps to change docking USB to 2.0
												to resolve the issue:
											</p>
											<ul>
												<li>
													Turn the unit on and at Getac Splash screen press F2 to go into BIOS.
													<ul>
														<li>
															If using a table press the Windows button then click Setup Utilities
														</li>
													</ul>
												</li>
												<li>
													Go to the advanced tab
												</li>
												<li>
													Click Device Configuration
												</li>
												<li>
													Click Docking USB
												</li>
												<li>
													Change from 3.0 to 2.0
												</li>
												<li>
													Press F10 to Exit &amp; Save Changes
												</li>
												<li>
													Click Yes
												</li>
												<li>
													Now test the GPS to see if the signal has improved
												</li>
											</ul>
											<p>
												If you are using an external antenna please check to make sure it is in the correct spot on the dock. Usually port C.
											</p>
										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: What do I do if I have more than one software that needs to use the GPS at the exact same time?
										</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: Us our V-GPS application that will split the GPS COM Port and push the data to multiple virtual COM Ports it creates.
												Then have your software point to those Virtual ports to get the data it needs from the GPS.
											</p>
										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: What if the GPS cannot be found when testing in G-Manager?</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: Before clicking the start button check to see if you do not have another program that is already using the GPS. If there
												is then close down those programs first then try clicking start again. Only one program can use the GPS at a
												time. If this is your first time attempting then please check your PO to make sure it was purchased with a GPS.
											</p>
										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: What should I do if I tested the GPS in G-Manager but it never acquires location?</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A:
											</p>
											<ul>
												<li>
													Make sure you're outside in the open are as buildings can block the GPS signal.
												</li>
												<li>
													Make sure you're not on a Dock just for the initial testing.
												</li>
												<li>
													Check to see if it is actually finding satellites and what the signal indicator shows for those satellites.
												</li>
												<li>
													If it is not finding satellites or if the signal quality is to low then it would need to go in for repair
												</li>
											</ul>
										</div>
									</div>
									<h3 class="faq-term-title faq-term-barcode">Barcode Scanner</h3>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: We open notepad as a test for our scanner but when we scan nothing shows up. Our software needs the scanner
											to be able to be in keyboard mode to type into notepad, how can we change it to this mode?</div>
										<div class="faq-content faq-closed faqTextColor" style="display: none;">
											<p class="p1 ">
												A:
											</p>
											<ul>
												<li>Download the Honeywell Driver
													<br>
													<a href='https://www.dropbox.com/s/ps171hfo3iphwtc/Honeywell%20Barcode%20Driver.zip?dl=0'>https://www.dropbox.com/s/ps171hfo3iphwtc/Honeywell%20Barcode%20Driver.zip?dl=0</a>
												</li>
												<li>Open Honeywell 5080-update.docx</li>
												<li>Scan the last barcode and it will put it into keyboard emulation mode</li>
											</ul>
										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: When we scan a barcode the data doesn't populate into our software. What is needed for this?</div>
										<div class="faq-content faq-closed faqTextColor" style="display: none;">
											<p>
												A: Normally software like this has you choose a COM port and Baud rate you need the scanner in. Now we have to put the barcode
												in COM Emulation Mode:
											</p>
											<ul>
												<li>Download Honeywell Driver for the scanner
													<br>
													<a href='https://www.dropbox.com/s/ps171hfo3iphwtc/Honeywell%20Barcode%20Driver.zip?dl=0'>https://www.dropbox.com/s/ps171hfo3iphwtc/Honeywell%20Barcode%20Driver.zip?dl=0</a>
												</li>
												<li>Unzip Driver</li>
												<li>Follow instructions in Honeywell 5080-update.docx</li>
												<li>The scanner's baud rate by default is 9600.</li>
												<li>Find the scanner in device manager and see what COM Port it was assigned.</li>
												<li>Change your software to match the COM Port and Baud rate</li>
												<li>Now when you scan it should pull data into your software</li>
											</ul>
										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: When we scan the PDF417 barcode nothing registers. How can we get the scanner to scan this type?
										</div>
										<div class="faq-content faq-closed faqTextColor" style="display: none;">
											<p>
												A:
											</p>
											<ul>

												<li>Download the Honeywell Driver
													<br>
													<a href='https://www.dropbox.com/s/ps171hfo3iphwtc/Honeywell%20Barcode%20Driver.zip?dl=0'>https://www.dropbox.com/s/ps171hfo3iphwtc/Honeywell%20Barcode%20Driver.zip?dl=0</a>
												</li>
												<li>Open the User Guide 5X10-80-UG.pdf</li>
												<li>Go to Page 111 and scan PDFENA1 to turn on PDF417 for your scanner</li>
											</ul>
										</div>
									</div>
									<h3 class="faq-term-title faq-term-rfid">RFID</h3>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: My unit came with RFID reader but how do I test it with my RFID tag?</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: Install the SmartTag software which can usually be found in the RFID folder of the drivers folder on the C Drive.
											</p>
											<ul>
												<li>
													Run SmartTag
												</li>
												<li>
													Right Click RFID Icon that appears
												</li>
												<li>
													Click Send UID Out
												</li>
												<li>
													Right Click RFID Icon again
												</li>
												<li>
													Click Keep Scanning
												</li>
												<li>
													Left Click RFID Icon
												</li>
												<li>
													A Box will appear which scans through the different RFID Tag types
												</li>
												<li>
													Place your RFID Tag near the RFID reader on the unit until it passes through all types
												</li>
												<li>
													If it can read your type of tag then it will appear with a number in the box of your RFID Tag
												</li>
												<li>
													If it doesn't you may need to check to see which type you have to see if it is compatible with our reader
												</li>
											</ul>
										</div>
									</div>
									<h3 class="faq-term-title faq-term-4g">4G</h3>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: Do I have to use Skylight to manage the 4G Connection?</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: No it is not required as Windows can manage the connection just fine. Here are some steps when installing the drive that
												will help:
											</p>
											<ul>
												<li>
													Download Latest Driver from our driver page for your model
												</li>
												<li>
													Unzip the driver
												</li>
												<li>
													Right Click configuration file and go to properties
												</li>
												<li>
													Uncheck read-only if it is checked then hit OK
												</li>
												<li>
													Open Configuration file
												</li>
												<li>
													Change FWUpdate=OFF to FWUpdate=Auto (Updates 4G card firmware to the latest)
												</li>
												<li>
													Change AUTOFWSIMMATCH=0 to AUTOFWSIMMATCH=1 (Changes Carrier Firmware based on SIM)
												</li>
												<li>
													Save changes and Exit
												</li>
												<li>
													Make sure you're still on the internet for 4G Card firmware to download and install

												</li>
												<li>
													Run Driver Setup file that is in the same folder with the configuration file
												</li>
												<li>
													Walk through default steps of installing driver
												</li>
											</ul>
											<p>
												This will allow you to have the driver installed without using skylight and the proper carrier will be chosen based on your
												SIM. Now you can manage the connection through Windows.
											</p>
										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: How can I find out the IMEI number of my 4G Card?</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A:
											</p>
											<ul>
												<li>
													If you have skylight installed click the square in the upper right corner (far left of the 4 icons)
												</li>
												<li>
													Click About
												</li>
												<li>
													It will now give you your IMEI number
												</li>
												<li>
													If you do not have skylight installed open the command prompt
												</li>
												<li>
													Type netsh mbn show interface and press enter
												</li>
												<li>
													The Device ID is your IMEI number
												</li>
											</ul>
										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: I cannot connect after clicking Connect. It starts to connect then instantly disconnects?</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: Please check your APN settings. A lot of times this will happen if you have the default carrier APN but you're supposed
												to be using a static APN so your unit gets a static IP from the carrier. Change the APN to what you need it to
												be and try again.
											</p>
										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: I use the unit on a vehicle dock and my signal quality is very bad. How do we correct this?
										</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: First question is, are you using external antenna? If you're not then follow these steps to change docking USB to 2.0
												to resolve the issue:
											</p>
											<ul>
												<li>
													Turn the unit on and at Getac Splash screen press F2 to go into BIOS.
													<ul>
														<li>
															If using a table press the Windows button then click Setup Utilities
														</li>
													</ul>
												</li>
												<li>
													Go to the advanced tab
												</li>
												<li>
													Click Device Configuration
												</li>
												<li>
													Click Docking USB
												</li>
												<li>
													Change from 3.0 to 2.0
												</li>
												<li>
													Press F10 to Exit &amp; Save Changes
												</li>
												<li>
													Click Yes
												</li>
												<li>
													Now test the 4G to see if the signal has improved
												</li>
												<li>
													If it still has not improved open G-Manager and click on the Antenna Tab
												</li>
												<li>
													Make sure the lower main check box is checked with no sub-check boxes checked an hit apply
												</li>
												<li>
													If the signal quality doesn't improve then test it off of the dock, if it's the same signal quality then the unit may need
													to come in for repair if other units work well in that same area.
												</li>
											</ul>
											<p>
												If you are using an external antenna please check to make sure it is in the correct spot on the dock.
											</p>
										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: Skylight is saying Mobile Broadband is off, laptop wireless switch is off, how do I turn it on?
										</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A:
											</p>
											<ul>
												<li>
													Click the arrow in the bottom right to open the system tray
												</li>
												<li>
													Right click the Getac Utility Icon (Looks like a gray gear with a blue circle around it)
												</li>
												<li>
													Click Quickbar
												</li>
												<li>
													If the second icon is X'd out then click it to turn the 4G back on.
												</li>
												<li>
													Check Skylight to see if it now on
												</li>
											</ul>
										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: Skylight says Mobile Broadband Device not detected and the quickbar shows the middle icon is grayed out with
											an X, how do we turn the broadband back on?</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: When the quickbar shows that it is gray that means it was disabled in BIOS. Please follow these steps to turn it back
												on:
											</p>
											<ul>
												<li>
													Reset the unit and press F2 at the Getac Splash screen
												</li>
												<li>
													Click the Advanced Tab
												</li>
												<li>
													Click Device Configuration
												</li>
												<li>
													Turn WWAN switch to ON
												</li>
												<li>
													Press F10 to Exit &amp; Save Changes
												</li>
												<li>
													Not your broadband should be enabled again
												</li>
											</ul>
										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: Skylight still says Mobile Broadband device not detected even though quickbar shows its turned on?
										</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: Open Control panel and see if the Sierra Mobile Broadband driver is installed. If it's not please install the latest driver
												from our driver page. If the driver is already installed please check device manager that it is enabled:
											</p>
											<ul>
												<li>
													Click Start flag button
												</li>
												<li>
													Right Click Computer and click manage
												</li>
												<li>
													Click Device Manager
												</li>
												<li>
													Click Network Adapters
												</li>
												<li>
													If Sierra Wireless Adapter shows a down arrow on it then it is disabled.
												</li>
												<li>
													Right Click the adapter and click enable
												</li>
											</ul>
										</div>
									</div>
									<h3 class="faq-term-title faq-term-battery">Battery</h3>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: I have a battery that charges and another that isn't recognized. How can I find out if the battery is bad or
											if it's the unit?</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: Have the unit on the AC Power then make sure the good battery can charge in both ports. If it can take the good battery
												out and attempt the non-charging battery in either port. If it cannot be recognized first thing is to make sure
												your EC BIOS is up to date from our Driver page, if not update and try again. If it is then check the battery
												serial number to see if it is still under warranty to be replaced or you will need to purchase a replacement
												from your re-seller.

											</p>
										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: I have one battery showing at 100% and the other at 70% but it isn't charging fully. Is my second battery going
											bad?
										</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: Not necessarily. This percentage is Windows reading the capacity of the battery. Please follow these steps to check if
												there is an actual difference between the two batteries
											</p>
											<ul>
												<li>
													Click the arrow in the bottom right to open the system tray
												</li>
												<li>
													Right click the Getac Utility
												</li>
												<li>
													Click G-Manager
												</li>
												<li>
													Click the Battery Tab
												</li>
												<li>
													Full Charge Capacity is what will let you know the capacity each battery can charge to. This number will degrade over time
													as the battery life of the unit decreases.
												</li>
												<li>
													If the 70% battery has a much lower Charging Capacity then it could point to the battery life decreasing.
												</li>
												<li>
													You can click start for Gauge reset to help calibrate the battery for a better use of its remaining capacity.
												</li>
											</ul>
										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: Is there a way to prolong the life of our batteries?</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: It depends on how you use the units. If you are in the field not on charger and only using the battery then you will want
												to keep battery settings in G-Manager as default. If you have the units on a dock all day long with minimally
												taking it out of your vehicle then the following settings can help extend the life of your battery
											</p>
											<ul>
												<li>
													Click the arrow in the bottom right to bring up the system tray
												</li>
												<li>
													Right click Getac Utility
												</li>
												<li>
													Click G-Manager
												</li>
												<li>
													Click the Battery Tab
												</li>
												<li>
													Click Eco Mode in the Charging Mode area
												</li>
												<li>
													Click OK to save changes
												</li>
											</ul>
											<p>
												This will charge your batteries only to 80% of their Max Capacity which will allow your batteries to life to be extended
												for in situations where you are charging the units the majority of the time. It's also good to keep your EC BIOS
												up to date as well.
											</p>
										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: It shows that only one of my two batteries is charging, is this normal?</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: Our units are designed to charge only one battery at a time.
											</p>
										</div>
									</div>
									<p class="faq-term-title p1">
										<span class="s1" style="font-size: 24pt; color: #515151;">
											<b>Update BIOS</b>

									</p>
									<h3 class="faq-term-title faq-term-f110">F110G1 Model:</h3>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: How do I update from SYS BIOS R2.XX to the latest R3.XX?</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: First you have to update to R2.06, then to R3.00 and then you can update to the latest R3.XX
											</p>
										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: I have SYS BIOS R1.XX and want to update to the latest R3.XX but it is giving me an error? How Can I get to
											the latest BIOS?</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: You will first need to update to R1.09, then to R3.00, then to the latest R3.XX BIOS.
											</p>
										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: I want to update to the latest EC BIOS but after I run the WinECFLashx64.exe it restarts then nothing else happens
											other than Windows loading like normal. How can I update the EC without using DOS?</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: If this happens you have to check with your IT Administrator to see if there is a program or policy that prevents any
												programs from being added to the run at start of windows list. The Windows EC Flashing tool has to start at windows
												after it resets but if it is prevented from doing that for one time only then you will not be able to flash it
												this way unless it's added as an exception.
											</p>
										</div>
									</div>
									<h3 class="faq-term-title faq-term-v110">V110G1 Model:</h3>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: How can I update from SYS BIOS R1.XX to the latest R3.XX?</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: First you have to update to R1.06, then to R3.01 and then to the latest R3.XX
											</p>
										</div>
									</div>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: How can I update from SYS BIOS R2.XX to the latest R3.XX?</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: First you have to update to R3.01 and then you can update to the latest R3.XX
											</p>
										</div>
									</div>
									<p class="faq-term-title p1">
										<span class="s1" style="font-size: 24pt; color: #515151;">
											<b>Dimming LCD</b>

									</p>
									<h3 class="faq-term-title faq-term-f110_lcd">F110:</h3>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: When I take the unit off the dock or AC Power the LCD instantly Dims. Is there a way to correct this?
										</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: Take the battery cover off then put it back on make sure you feel all the snaps snap in place and then lock it down. See
												if this corrects the issue. If the unit still dims on battery only after doing this it will need to go in for
												RMA.
											</p>
										</div>
									</div>
									<h3 class="faq-term-title faq-term-v110_lcd">V110:</h3>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: When I take the unit off the dock or AC Power the LCD instantly Dims. Adjusting brightness up or down doesn't
											help at all only while on battery only. Is there a way to correct this?
										</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: Please open both battery doors making sure there is no debris to prevent door from closing
												<span class="Apple-converted-space">&nbsp; then close them. If this doesn't correct the issue then it will need to go in for RMA.

											</p>
										</div>
									</div>
									<h3 class="faq-term-title faq-term-configuring">Configuring Buttons</h3>
									<div class="faq-wrap">
										<div class="faq-title faq-closed">Q: Is there a way to customize the P1 or P2 buttons?</div>
										<div class="faq-content faq-closed" style="display: none;">
											<p>
												A: Yes, please download the following button configuration utility and follow the instructions within.
											</p>
										</div>
									</div>

								</div>

							</div>
						</div>
			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center">Copyright &copy; Getac Inc. All rights reserved.
			</footer>
			</div>

		</body>

	</html>