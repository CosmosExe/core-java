class JobPortal{
	static String[] searchJobsByCompany(String companyName){
		if(companyName == "Microsoft"){
			String microsoftJobNames[] = {"Azure Cloud Architect","HoloLens Optical Engineer","Xbox Live Service Lead","Quantum Computing Researcher","Bing Search Relevance Engineer","Windows Kernel Developer","LinkedIn Ads Strategist","M635 Security Consultant","GitHub Developer Advocate","Surface Hardware Designer","Teams Lifecycle Manager","VS Code Core Contributor","Power Platfrom Specialist","DirectX Graphics Engineer","MSN Contect Curator","Microsoft Research Scientist","Office 365 Deployement Lead","Intune Device Manager","SharePoint Solutions Lead",".NET Ecosystem Architect"};
			return microsoftJobNames;
		}
		else if(companyName == "Amazon"){
		String amazonJobNames[] = {"AWS Solutions Architect","Prime Video COntect Stratesgist","Alexa Voice Interaction Designer","Kindle Hardware Specialist","Fulfillment Center Ops Manager","Amazon Pharmacy Pharmacist","Zoox Autonomous Vehicle Engineer","Kuiper Satellite Comm Engineer","Twitch Community Manager","Whole Foods MErchandise","Amazon Fresh Supply Lead","Last Mile Logistics Optimizer","Audible Content Produccer","Amazon Games UI Artist","Ring Security Systems Specialist","Amazon Advertising Sales Exec","Global Procurement Manager","Robotic Process Automator","Fulfillment Systems Analyst","Amazon Go Store Tech"};
		return amazonJobNames;
		}
		else if(companyName == "Google"){
			String googleJobNames[] = {"Search Quality Rater","ANdroid Kernel Engineer","Waymo Sensor Fusion Expert","YouTube Creator Strategist","DeepMind AI Ethicist","Google Cloud Billing Specialist","Pixel Camera Lead","Flutter Developer Relations","Chrome OS Security Lead","Firebase Growth Manager","Google Workspace Evangelist","Looker Data Modeler","Mandiant Threat Hunter","Verily Bio-informatics Lead","Fitbit Mandiant Threat Hunter","Verify Bio-Informatics Lead","Waze Community Editor","YouTube Kids Safety Policy","Stadia Systems Engineer","Vertex AI Product Lead"};
			return googleJobNames;
		}
		else if(companyName == "Meta"){
			String metaJobNames[] = {"Metaverse World Builder","WhatsApp Privacy Engineer","Instagram Reels Straight","Reality Labs Haptics Lead","Threads Growth Product Manager","Facebook News Integrity Lead","PyTorch Specialist","Horizon Worlds Community Lead","Meta Quest UX Researcher","Spark AR Creator Support","Portal Hardware Lead","Ads Manager API Specialist","Social Discovery Analyst","Metaverse Avatar Artist","Data Privacy Program Lead","Graph API Infrastructure Lead","Messenger Product Designer","Content Governance Analyst"};
			return metaJobNames;
		}
		else if(companyName == "Apple"){
			String appleJobNames[] = {"iOS Frameworks Engineer","Swift Compiler Developer","Mac Hardware Product Designer","Apple TV+ Production Lead","Vision Pro Spatial Designer","iCloud Storage Architect","Apple Music Editorial Lead","Siri Natural Language Lead","watchOS UI Designer","Apple Maps GIS Specialist","M3 Chip Design Engineer","Apple News Editor","Safari Performance Lead","App Store App Reviewerd","Retail Creative Pro","Apple Pay Risk Analyst","HomePod Audio Engineer","HealthKit Data Scientist","CoreML Integration Lead","Final Cut Pro Developer"};
			return appleJobNames;
		}
		else if(companyName == "Tesla"){
			String teslaJobNames[] = {"Autopilot AI Researcher", "Battery Cell Chemist", "Gigafactory Ops Manager", "Supercharger Project Lead", "Vehicle Firmware Engineer", "Solar Roof Installer", "Dojo System Architect", "Quality Control Inspector", "Thermal Design Engineer", "Energy Storage Sales", "Material Science Lead", "HVAC Design Engineer", "Collision Repair Tech", "Chassis Design Engineer", "Supply Chain Planner", "Service Center Manager", "Infotainment UI Designer", "Power Electronics Engineer", "Safety Systems Lead", "Autonomous Driving Test Driver"};
			return teslaJobNames;
		}
		else if(companyName == "Adobe"){
			String adobeJobNames[] = {"Photoshop Product Lead", "Creative Cloud Architect", "Magento Backend Developer", "Acrobat UX Designer", "AEM Solutions Architect", "Digital Media Sales", "Firefly AI Ethicist", "Illustrator Core Engineer", "InDesign Layout Specialist", "Experience Manager Lead", "Stock Content Curator", "Document Cloud Consultant", "Premier Pro Video Lead", "Adobe Sign Integration", "Brand Designer", "Strategic Account Manager", "Cloud Platform Engineer", "Font Designer", "Customer Success Lead", "Analytics Implementation Consultant"};
			return adobeJobNames;
		}
		else if(companyName == "NVIDIA"){
			String nvidiaJobNames[] = {"GPU Architect", "CUDA Software Engineer", "Deep Learning Scientist", "Omniverse Platform Lead", "Ray Tracing Research", "Hardware Verification Lead", "GeForce Marketing Manager", "Auto AI Safety Expert", "Data Center Architect", "IC Design Engineer", "NLU Researcher", "Gaming Developer Relations", "Physical Design Engineer", "Supply Chain Analyst", "Embedded Systems Lead", "Tegra Processor Lead", "AI Infrastructure Engineer", "Network Security Architect", "Cloud Gaming Engineer", "FPGA Design Specialist"};
			return nvidiaJobNames;
		}
		else if(companyName == "Intel"){
			String intelJobNames[] = {"Silicon Design Engineer", "Foundry Services Lead", "Process Technology Research", "Package Design Architect", "BIOS Firmware Developer", "Fulfillment Logistics", "Strategic Marketing Lead", "Wafer Fab Technician", "Graphics Software Dev", "Product Security Expert", "Yield Analysis Engineer", "AI Model Optimizer", "Validation Manager", "Server Architect", "Thermal Mechanic Lead", "Logic Design Specialist", "Sustainability Director", "Government Relations Lead", "FPGA Application Engineer", "Memory Technology Lead"};
			return intelJobNames;
		}
		else if(companyName == "Salesforce"){
			String salesforceJobNames[] = {"CRM Solutions Architect", "MuleSoft Integration Lead", "Slack Product Manager", "Tableau Data Visionary", "Success Guide", "Pardot Marketing Lead", "Trailhead Content Writer", "Einstein AI Scientist", "AppExchange Strategist", "Account Executive", "Platform Security Engineer", "Lightning Web Dev", "Customer Success Architect", "Vlocity Industry Lead", "Solution Engineer", "Revenue Ops Manager", "Diversity Inclusion Lead", "Global Real Estate Manager", "Non-Profit Cloud Lead", "Health Cloud Specialist"};
			return salesforceJobNames;
		}
		else if(companyName == "Spotify"){
			String spotifyJobNames[] = {"Music Personalization Lead", "Podcast Content Manager", "Audio Quality Engineer", "Ad Studio Specialist", "Artist Relations Manager", "Label Partnership Lead", "Discovery Engine Dev", "Brand Sales Exec", "Data Curator", "Backend Infrastructure", "Mobile App Developer", "Global Strategy Lead", "Payment Systems Analyst", "Social Media Manager", "Product Insight Analyst", "Web API Developer", "Licensing Coordinator", "Audio Research Scientist", "Community Support Lead", "Growth Marketing Manager"};
			return spotifyJobNames;
		}
		else if(companyName == "Twitter"){
			String twitterJobNames[] = {"Product Reliability Lead", "Ad Server Engineer", "Safety Policy Analyst", "Content Moderation Lead", "Public Policy Manager", "Brand Designer", "Verification Specialist", "Account Security Expert", "API Relations Lead", "Video Infrastructure", "Global Sales Manager", "Data Science Lead", "Communications Director", "Privacy Counsel", "User Research Lead", "System Admin", "Compliance Officer", "Machine Learning Dev", "Client Partner", "Trends Curator"};
			return twitterJobNames;
		}
		else if(companyName == "Oracle"){
			String oracleJobNames[] = {"Database Administrator", "OCI Cloud Architect", "NetSuite Consultant", "ERP Solutions Lead", "Java Language Architect", "Cloud Security Sales", "SaaS Implementation Lead", "Oracle Health IT Lead", "Field Service Tech", "Middleware Developer", "Financial Analyst", "Data Warehouse Expert", "Applications Engineer", "Supply Chain Lead", "HRIS Specialist", "Legal Tech Specialist", "Technical Writer", "Sales Ops Manager", "Public Sector Account Exec", "MySQL Performance Lead"};
			return oracleJobNames;
		}
		else if(companyName == "IBM"){
			String ibmJobNames[] = {"Quantum Computing Lead", "Watson AI Consultant", "Mainframe Modernizer", "Hybrid Cloud Architect", "Cybersecurity Analyst", "IBM Consulting Partner", "Red Hat Synergy Lead", "Blockchain Developer", "Z Systems Engineer", "Data Privacy Officer", "Enterprise Sales Exec", "Research Scientist", "Automation Specialist", "Infrastructure Manager", "UX Designer", "Software Asset Manager", "Sustainability Lead", "Global Procurement", "Project Management Lead", "DevOps Engineer"};
			return ibmJobNames;
		}
		else if(companyName == "LinkedIn"){
			String linkedInJobNames[] = {"Talent Solutions Lead", "Economic Graph Researcher", "Sales Navigator Expert", "Member Trust Specialist", "Ads Infrastructure Engineer", "Learning Content Editor", "B2B Marketing Manager", "Growth Engineer", "Data Privacy Counsel", "Search Relevance Engineer", "Recruiter Systems Lead", "Community Management Lead", "Editorial Strategist", "Global Events Planner", "User Insights Researcher", "Brand Designer", "Mobile Platform Lead", "Business Development Manager", "Network Reliability Engineer", "Identity Systems Engineer"};
			return linkedInJobNames;
		}
		else if(companyName == "Cisco"){
			String ciscoJobNames[] = {"Network Security Architect", "Meraki Cloud Engineer", "IoT Solutions Architect", "Webex Product Manager", "Hardware Signal Integrity", "Supply Chain Risk Analyst", "Technical Support Engineer", "Collaboration Sales Exec", "Data Center Specialist", "Silicon Photonics Engineer", "Global Logistics Manager", "Network Software Developer", "Cybersecurity Analyst", "Enterprise Account Manager", "RF Systems Engineer", "Wireless Protocol Expert", "Customer Experience Lead", "Digital Transformation Lead", "FPGA Design Engineer", "Government Affairs Lead"};
			return ciscoJobNames;
		}
		else if(companyName == "Samsung"){
			String samsungJobNames[] = {"OLED Display Researcher", "Exynos Chip Architect", "Foundry Process Engineer", "Galaxy Product Designer", "SmartThings IoT Dev", "Memory Fabric Lead", "Semiconductor Sales", "Consumer Electronics Lead", "6G Research Scientist", "Supply Chain Coordinator", "Camera Sensor Specialist", "Battery Safety Engineer", "Mobile UX Designer", "Home Appliance Lead", "Global Marketing Manager", "Hardware Verification Lead", "Software Quality Engineer", "Strategic Procurement", "Patent Attorney", "Retail Experience Manager"};
			return samsungJobNames;
		}
		else if(companyName == "Dell"){
			String dellJobNames[] = {"Server Hardware Lead", "Storage Solutions Architect", "Alienware Product Manager", "Supply Chain Strategist", "Technical Support Lead", "Global Sales Operations", "Cloud Infrastructure Lead", "Data Center Consultant", "ESG Program Manager", "Hardware Test Engineer", "Cybersecurity Architect", "Precision Workstation Lead", "Client Solutions Manager", "Logistics Analyst", "Manufacturing Engineer", "Digital Marketing Lead", "Enterprise Account Exec", "Financial Services Lead", "Software Dev Manager", "Customer Success Manager"};
			return dellJobNames;
		}
		else if(companyName == "Uber"){
			String uberJobNames[] = {"Eats Operations Manager", "Marketplace Pricing Lead", "Safety Systems Engineer", "Rider Experience Designer", "Freight Logistics Lead", "Mapping Data Scientist", "Autonomous Driving Lead", "Policy & Communications", "Fraud Detection Analyst", "In-App Ad Specialist", "Global Expansion Lead", "Backend Systems Engineer", "InsurTech Product Lead", "Payment Platform Lead", "Driver Relations Manager", "Data Infrastructure Lead", "Legal Compliance Counsel", "Strategic Finance Lead", "Mobile iOS Developer", "Customer Support Lead"};
			return uberJobNames;
		}
		else if(companyName == "Airbnb"){
			String airbnbJobNames[] = {"Community Policy Lead", "Trust & Safety Specialist", "Search Discovery Lead", "Experience Design Lead", "Host Relations Manager", "Global Tax Analyst", "Homes Business Lead", "Data Science Manager", "Localization Manager", "Brand Creative Director", "Mobile Product Engineer", "Infrastructure Architect", "Payments Risk Analyst", "Marketplace Dynamics Lead", "Public Policy Manager", "Strategic Partnerships", "Travel Trends Researcher", "Accessibility Lead", "Content Strategist", "Account Security Expert"};
			return airbnbJobNames;
		}
		else if(companyName == "Netflix"){
			String netflixJobNames[] = {"Content Delivery Engineer", "Studio Tech Specialist", "Global Tax Analyst", "VFX Pipeline TD", "Ads Product Manager", "Consumer Insights Lead", "Streaming SRE", "Personalization Scientist", "Open Connect Partner", "Legal Counsel Content", "Payments Strategy Lead", "Animation Production Manager", "Cloud Infrastructure Security", "UI Engineer TV", "Editorial Curator", "Creative Marketing Lead", "Data Science Manager", "Localization Project Manager", "Talent Acquisition Partner", "Post Production Supervisor"};
			return netflixJobNames;
		}
		else if(companyName == "Paypal"){
			String paypalJobNames[] = {"Fintech Solutions Lead", "Risk Modeling Scientist", "Crypto Product Manager", "Payment Gateway Engineer", "Venmo Growth Lead", "Global Compliance Lead", "Treasury Ops Manager", "Checkout UX Designer", "Fraud Prevention Lead", "B2B Sales Executive", "Mobile Wallet Developer", "Database Administrator", "Brand Communications", "API Integration Lead", "Customer Identity Lead", "Strategic Partnership", "Financial Crimes Analyst", "Infrastructure Lead", "Web Performance Lead", "Data Analytics Manager"};
			return paypalJobNames;
		}
		else if(companyName == "Shopify"){
			String shopifyJobNames[] = {"Merchant Success Lead", "Storefront API Developer", "App Ecosystem Lead", "Retail Hardware Specialist", "Shop Pay Product Lead", "E-commerce Consultant", "Theme Dev Advocate", "Logistics Network Lead", "Global Payments Lead", "SEO Strategy Expert", "Talent Scout", "Technical Support Lead", "Backend Systems Lead", "Product Designer", "Data Integrity Lead", "Financial Services Lead", "Content Marketing Lead", "Developer Relations", "Sustainability Lead", "Brand Strategist"};
			return shopifyJobNames;
		}
		else if(companyName == "Intuit"){
			String intuitJobNames[] = {"TurboTax Tax Expert", "QuickBooks Product Lead", "Mint Personal Finance Mgr", "Credit Karma Data Scientist", "Mailchimp Marketing Lead", "Small Biz Success Coach", "FinTech Compliance Officer", "AI Personalization Lead", "SaaS Platform Architect", "Mobile Banking Specialist", "Payroll Systems Analyst", "Cloud Security Engineer", "UX Content Strategist", "Strategic Partner Lead", "Global Talent Acquisition", "Data Integrity Engineer", "Financial Services Sales", "Customer Care Manager", "Enterprise Risk Manager", "Open Source Contributor"};
			return intuitJobNames;
		}
		else if(companyName == "Zoom"){
			String zoomJobNames[] = {"Video Infrastructure Lead", "Zoom Phone Specialist", "Webinar Success Manager", "Virtual Events Architect", "Global Sales Operations", "Collaboration Consultant", "Network Security Lead", "Frontend UI Developer", "Cloud Recording Specialist", "Mobile App Engineer", "Technical Support Lead", "Government Relations Mgr", "Encryption Specialist", "Strategic Account Exec", "Product Marketing Lead", "Audio Processing Engineer", "Interoperability Specialist", "Brand Identity Designer", "SaaS Growth Manager", "Developer Platform Lead"};
			return zoomJobNames;
		}
		else if(companyName == "Square"){
			String squareJobNames[] = {"Point of Sale Specialist", "Cash App Backend Lead", "Seller Growth Manager", "Hardware Design Engineer", "Risk & Fraud Analyst", "Payment Platform Lead", "Small Biz Lending Mgr", "Crypto Infrastructure Lead", "TBD Web5 Developer", "Product Design Lead", "Embedded Systems Dev", "Banking Operations Lead", "Global Compliance Counsel", "Strategic Partnerships", "Mobile iOS Engineer", "Data Science Analyst", "E-commerce Solutions", "Brand Marketing Lead", "Customer Success Lead", "Financial Reporting Mgr"};
			return squareJobNames;
		}
		else if(companyName == "Atlassian"){
			String atlassianJobNames[] = {"Jira Product Manager", "Confluence Content Lead", "Trello Growth Engineer", "Bitbucket Pipeline Lead", "Agile Coach Consultant", "DevOps Solutions Lead", "Cloud Migrations Expert", "Site Reliability Engineer", "Product Design Lead", "Technical Writer", "Strategic Account Mgr", "Global Talent Scout", "Platform Security Lead", "Workflow Automation Dev", "Data Privacy Officer", "Enterprise Sales Exec", "Customer Success Mgr", "Community Manager", "Backend Systems Lead", "Internal Tools Developer"};
			return atlassianJobNames;
		}
		else if(companyName == "Pinterest"){
			String pinterestJobNames[] = {"Visual Search Scientist", "Creator Growth Lead", "Ad Ranking Engineer", "Shopping Product Manager", "Inclusion & Diversity Lead", "Data Infrastructure Lead", "Brand Design Lead", "Mobile Android Dev", "Content Safety Analyst", "Machine Learning Lead", "Global Sales Manager", "User Research Lead", "Growth Marketing Mgr", "Platform Security Lead", "Strategic Partnership Mgr", "Editorial Curator", "Copywriter", "Public Policy Manager", "Finance Systems Lead", "Recruiting Partner"};
			return pinterestJobNames;
		}
		else if(companyName == "Snowflake"){
			String snowflakeJobNames[] = {"Data Cloud Architect", "Warehouse Optimization Mgr", "Field CTO", "Sales Engineer", "Product Marketing Mgr", "Cloud Security Architect", "Data Sharing Specialist", "Infrastructure Engineer", "Strategic Account Exec", "Technical Support Eng", "Partner Success Manager", "Data Science Lead", "Legal Counsel Tech", "Global Logistics Lead", "Customer Success Mgr", "Database Kernel Lead", "UI/UX Designer", "DevOps Engineer", "Marketing Analytics Lead", "Internal Audit Manager"};
			return snowflakeJobNames;
		}
		else if(companyName == "Unity"){
			String unityJobNames[] = {"Game Engine Engineer", "Real-time 3D Specialist", "Graphics Programmer", "XR Solutions Architect", "Unity Ads Manager", "Gaming Success Lead", "Mobile SDK Developer", "Dev Relations Manager", "Animation Tool Lead", "Technical Artist", "Simulation Engineer", "Cloud Build Lead", "Strategic Sales Exec", "Educational Content Lead", "Automotive 3D Designer", "Global Account Mgr", "Product Security Lead", "Physics Engine Dev", "UI Frameworks Lead", "Data Science Manager"};
			return unityJobNames;
		}
		else if(companyName == "ByteDance"){
			String byteDanceJobNames[] = {"TikTok Content Strategist", "Algorithm Engineer", "Live Streaming Product", "Global Policy Manager", "E-commerce Ads Lead", "Data Security Architect", "Creator Relations Mgr", "Machine Learning Lead", "Mobile iOS Developer", "Brand Marketing Exec", "Monetization Strategist", "User Growth Lead", "Public Relations Mgr", "UI/UX Designer", "Video Tech Specialist", "Legal Compliance Lead", "Global Supply Chain", "HR Ops Manager", "Software Engineer", "Research Scientist"};
			return byteDanceJobNames;
		}
		else if(companyName == "ServiceNow"){
			String serviceNowJobNames[] = {"Workflow Automation Lead", "ITSM Solutions Architect", "Now Platform Developer", "Creator Workflows Lead", "Impact Strategy Manager", "Employee Experience Expert", "Customer Service Mgmt Lead", "Security Operations Analyst", "Governance Risk Compliance", "Asset Management Lead", "Platform UI Architect", "Strategic Portfolio Mgr", "Configuration Web Dev", "Predictive Intelligence Lead", "Cloud Observability Eng", "Digital Product Manager", "Global Talent Partner", "Solution Sales Exec", "Technical Account Mgr", "Instance Reliability Eng"};
			return serviceNowJobNames;
		}
		else if(companyName == "Workday"){
			String workdayJobNames[] = {"HCM Solution Architect", "Financial Management Lead", "Prism Analytics Expert", "Adaptive Planning Consultant", "Extend App Developer", "Peakon Employee Voice", "VNDLY Integration Lead", "Strategic Sourcing Mgr", "Talent Optimization Lead", "Payroll Compliance Expert", "Enterprise Sales Director", "Cloud Platform Engineer", "UX Product Designer", "Data Privacy Counsel", "Customer Success Manager", "Implementation Partner", "Global Payroll Analyst", "System Security Lead", "Mobile App Engineer", "Business Process Designer"};
			return workdayJobNames;
		}
		else if(companyName == "DoorDash"){
			String doorDashJobNames[] = {"Dasher Experience Lead", "Merchant Strategy Mgr", "Logistics Algorithm Eng", "Drive Platform Lead", "New Verticals Manager", "Ads & Promotions Lead", "Consumer Growth Ops", "Policy & Government Affairs", "Fraud & Identity Analyst", "Supply Chain Planner", "Catering Ops Lead", "Mobile iOS Engineer", "Backend Systems Architect", "Marketplace Pricing Lead", "Brand Marketing Manager", "Customer Support Systems", "Data Science Associate", "Corporate Strategy Lead", "Diversity & Inclusion Lead", "Software Quality Lead"};
			return doorDashJobNames;
		}
		else if(companyName == "Instacart"){
			String instacartJobNames[] = {"Shopper Operations Lead", "Retail Partnership Mgr", "Catalog Data Architect", "Ads Product Manager", "Fulfillment Logistics Eng", "Consumer App Designer", "Payment Integrity Lead", "Brand Partnership Lead", "Machine Learning Scientist", "Care Systems Manager", "Growth Marketing Lead", "Inventory Tech Specialist", "Legal Regulatory Counsel", "Strategic Finance Analyst", "Software Engineer Search", "Corporate Communications", "Supply Dynamics Lead", "Product Insights Researcher", "Security Engineer", "Talent Sourcer"};
			return instacartJobNames;
		}
		else if(companyName == "Peloton"){
			String pelotonJobNames[] = {"Connected Fitness Lead", "Streaming Content Producer", "Hardware Design Engineer", "Instructor Relations Mgr", "Music Licensing Specialist", "Global Retail Ops", "Supply Chain Manager", "Member Support Lead", "Apparel Product Manager", "Software Quality Engineer", "E-commerce Architect", "Brand Creative Director", "Data Analyst Subscription", "Firmware Engineer", "Logistics Coordinator", "Health & Wellness Advisor", "Marketing Analytics Lead", "Community Manager", "Mechanical Engineer", "Systems Administrator"};
			return pelotonJobNames;
		}
		else if(companyName == "Robinhood"){
			String robinhoodJobNames[] = {"Brokerage Ops Manager", "Crypto Product Lead", "Financial Compliance Lead", "Securities Settlement Lead", "Gold Subscription Mgr", "Mobile UI Designer", "Risk Management Analyst", "Investment Strategy Lead", "Backend Engineer Trading", "Customer Experience Lead", "Legal Counsel Finance", "Brand Marketing Manager", "Data Science Researcher", "Infrastructure Security", "Public Relations Lead", "Internal Audit Manager", "Corporate Strategy", "Product Counsel", "Security Engineer", "Growth Analyst"};
			return robinhoodJobNames;
		}
		else if(companyName == "Snapchat"){
			String snapchatJobNames[] = {"AR Lens Designer", "Spectacles Hardware Lead", "Camera Platform Engineer", "Bitmoji Product Manager", "Spotlight Content Lead", "Ad Tech Solutions Arch", "Computer Vision Scientist", "Trust & Safety Lead", "Creator Relations Mgr", "Global Brand Strategy", "Privacy Engineer", "Monetization Lead", "Mobile Android Engineer", "Messaging Product Lead", "Data Infrastructure", "User Research Lead", "Legal IP Counsel", "Communications Manager", "Sales Operations Lead", "Financial Analyst"};
			return snapchatJobNames;
		}
		else if(companyName == "Dropbox"){
			String dropboxJobNames[] = {"Cloud Storage Architect", "HelloSign Product Lead", "DocSend Growth Manager", "Sync Engine Specialist", "Collaboration Lead", "Security Privacy Officer", "User Experience Researcher", "Product Marketing Mgr", "Customer Success Lead", "Backend Systems Lead", "Mobile App Developer", "Strategic Account Exec", "Data Integrity Engineer", "Infrastructure Architect", "Brand Designer", "Global Communications", "Finance Systems Analyst", "Legal Counsel Tech", "Talent Acquisition", "Sales Operations"};
			return dropboxJobNames;
		}
		else if(companyName == "Datadog"){
			String datadogJobNames[] = {"Observability Architect", "Cloud Monitoring Lead", "APM Product Manager", "Log Management Expert", "Security Labs Researcher", "Solutions Engineer", "Technical Writer", "Field Marketing Manager", "Backend Scalability Eng", "Site Reliability Lead", "Frontend Web Developer", "Data Science Analyst", "Strategic Sales Exec", "Customer Success Eng", "Product Designer", "Community Advocate", "Internal Tools Lead", "Recruiting Manager", "Legal Counsel", "Financial Controller"};
			return datadogJobNames;
		}
		else if(companyName == "Palantir"){
			String palantirJobNames[] = {"Forward Deployed Eng", "Foundry Platform Lead", "Gotham Solutions Arch", "Apollo DevOps Engineer", "Data Integration Lead", "Privacy & Civil Liberties", "Business Development Mgr", "Strategic Researcher", "Information Security Eng", "UI/UX Designer", "Technical Lead", "Global Operations Mgr", "Legal Counsel", "Product Specialist", "Account Executive", "Recruiter", "Deployment Strategist", "Internal Systems Lead", "Security Analyst", "Financial Lead"};
			return palantirJobNames;
		}
		else if(companyName == "Coinbase"){
			String coinbaseJobNames[] = {"Crypto Exchange Architect", "Institutional Sales Lead", "Wallet Product Manager", "Staking Systems Lead", "Web3 Developer Advocate", "Financial Risk Analyst", "Security Engineer", "Compliance Officer", "Global Expansion Lead", "Consumer Growth Lead", "Data Science Manager", "Blockchain Engineer", "Legal Counsel Regulatory", "Communications Director", "Brand Strategist", "Account Security Lead", "Payment Infrastructure", "Backend Developer", "Product Designer", "Talent Partner"};
			return coinbaseJobNames;
		}
		else if(companyName == "Discord"){
			String discordJobNames[] = {"Community Product Lead", "Voice & Video Engineer", "Nitro Growth Manager", "Trust & Safety Specialist", "Bot Ecosystem Lead", "Global Sales Manager", "Mobile iOS Developer", "Infrastructure Architect", "Brand Designer", "Data Scientist", "Marketing Manager", "Legal Counsel", "Customer Support Lead", "Security Engineer", "Product Designer", "Project Manager", "Software Engineer", "Systems Administrator", "Recruiter", "Content Moderator"};
			return discordJobNames;
		}
		else if(companyName == "Slack"){
			String slackJobNames[] = {"Workflow Builder Lead", "Enterprise Grid Architect", "Channel Strategy Manager", "Platform Developer Advocate", "Integrations Engineer", "Customer Success Manager", "Global Security Compliance", "Product Designer", "Backend Systems Engineer", "Mobile iOS Developer", "Data Scientist", "Sales Operations Lead", "Brand Marketing Manager", "User Research Lead", "Growth Product Manager", "Content Strategist", "Technical Writer", "Internal Tools Dev", "Software Quality Engineer", "Strategic Account Exec"};
			return slackJobNames;
		}
		else if(companyName == "ZoomInfo"){
			String zoomInfoJobNames[] = {"Data GTM Strategist", "Sales Intelligence Analyst", "Account Executive", "Product Management Lead", "Data Acquisition Engineer", "CRM Integration Specialist", "Machine Learning Engineer", "Content Operations Lead", "Global Marketing Manager", "Customer Onboarding Specialist", "Enterprise Solutions Architect", "Database Integrity Lead", "Revenue Operations Manager", "UX Designer", "Software Engineer", "Demand Generation Lead", "HR Business Partner", "Legal Counsel", "Financial Analyst", "Security Engineer"};
			return zoomInfoJobNames;
		}
		else if(companyName == "Twilio"){
			String twilioJobNames[] = {"Cloud Communications Architect", "API Product Manager", "SendGrid Email Specialist", "Segment Data Engineer", "Developer Relations Lead", "Global Sales Executive", "Telephony Infrastructure Eng", "Security Privacy Officer", "Solution Architect", "Technical Support Lead", "Account Manager", "Brand Designer", "Mobile SDK Developer", "Backend Developer", "Product Marketing Lead", "Strategic Partnerships", "Data Science Manager", "Systems Administrator", "Recruiter", "Legal Counsel"};
			return twilioJobNames;
		}
		else if(companyName == "Splunk"){
			String splunkJobNames[] = {"Data Observability Lead", "Security Operations Specialist", "Cloud Platform Engineer", "Log Analytics Expert", "Solutions Architect", "Technical Support Engineer", "Global Sales Manager", "Product Marketing Manager", "Strategic Account Exec", "Backend Software Engineer", "UX Product Designer", "Data Science Researcher", "Customer Success Manager", "Technical Writer", "Compliance Officer", "Internal Audit Lead", "Systems Engineer", "Partner Success Manager", "Field Marketing Lead", "Recruiting Partner"};
			return splunkJobNames;
		}
		else if(companyName == "HubSpot"){
			String hubSpotJobNames[] = {"Inbound Marketing Specialist", "CRM Product Manager", "Customer Success Coach", "Sales Hub Strategist", "CMS Developer", "Global Growth Manager", "Content Marketing Lead", "Data Privacy Analyst", "UX Researcher", "Software Engineer", "Technical Support Lead", "Brand Designer", "Partner Program Manager", "Revenue Ops Analyst", "People Operations Manager", "Product Analyst", "Mobile App Developer", "Backend Systems Lead", "Internal Communications", "Legal Counsel"};
			return hubSpotJobNames;
		}
		else if(companyName == "Okta"){
			String oktaJobNames[] = {"Identity Access Architect", "Customer Identity Lead", "Zero Trust Strategist", "Security Solutions Engineer", "Product Manager Auth0", "Global Sales Director", "Technical Support Eng", "Cloud Infrastructure Lead", "Legal Counsel Privacy", "Marketing Analytics Manager", "Software Engineer", "UX Designer", "Data Scientist", "Customer Success Manager", "Strategic Partnerships", "Brand Designer", "Technical Writer", "Sales Operations", "People Researcher", "Systems Admin"};
			return oktaJobNames;
		}
		else if(companyName == "Zendesk"){
			String zendeskJobNames[] = {"Customer Experience Lead", "Sunshine Platform Architect", "Support Systems Consultant", "Product Manager CRM", "Global Sales Operations", "Technical Support Lead", "Software Engineer", "UX Product Designer", "Data Science Manager", "Marketing Manager", "Brand Strategist", "Account Executive", "Customer Success Associate", "Implementation Specialist", "Security Engineer", "Internal Tools Dev", "Legal Counsel", "Financial Analyst", "Recruiter", "Office Experience Mgr"};
			return zendeskJobNames;
		}
		else if(companyName == "Autodesk"){
			String autodeskJobNames[] = {"AutoCAD Product Lead", "BIM Solutions Architect", "Revit Software Engineer", "Maya Graphics Programmer", "Fusion 360 Designer", "Manufacturing Strategy Lead", "Global Sales Manager", "Technical Support Lead", "Product Marketing Manager", "Cloud Infrastructure Eng", "Data Science Researcher", "UX Designer", "Strategic Account Exec", "Customer Success Lead", "Sustainability Program Mgr", "Legal Counsel", "Finance Manager", "Brand Designer", "Systems Administrator", "Recruiter"};
			return autodeskJobNames;
		}
		else if(companyName == "Cloudflare"){
			String cloudflareJobNames[] = {"Edge Computing Architect", "DDoS Mitigation Lead", "Network Security Engineer", "Workers Platform Manager", "Global Sales Executive", "Technical Support Lead", "Product Marketing Manager", "Data Privacy Counsel", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return cloudflareJobNames;
		}
		else if(companyName == "CrowdStrike"){
			String crowdStrikeJobNames[] = {"Falcon Platform Architect", "Threat Hunter", "Incident Response Lead", "Cybersecurity Researcher", "Global Sales Manager", "Technical Support Eng", "Cloud Security Lead", "Product Marketing Manager", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst"};
			return crowdStrikeJobNames;
		}
		else if(companyName == "Palo Alto Networks"){
			String paloAltoJobNames[] = {"Prisma Cloud Architect", "Cortex XDR Specialist", "Network Security Engineer", "Threat Intelligence Analyst", "Global Sales Manager", "Technical Support Lead", "Product Marketing Manager", "Security Consultant", "Software Engineer", "UX Designer", "Data Scientist", "Legal Counsel", "Finance Analyst", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Systems Engineer", "Recruiter", "Marketing Analyst", "Cybersecurity Researcher"};
			return paloAltoJobNames;
		}
		else if(companyName == "Fortinet"){
			String fortinetJobNames[] = {"FortiGate Lead Developer", "Network Security Specialist", "Cloud Security Architect", "Global Channel Manager", "Technical Support Engineer", "Product Manager", "Hardware Design Engineer", "Software QA Engineer", "Strategic Account Exec", "Security Analyst", "Marketing Coordinator", "UX Designer", "Data Integrity Lead", "Legal Counsel", "Finance Systems Mgr", "Customer Success Mgr", "Systems Administrator", "Recruiter", "Technical Writer", "Field Engineer"};
			return fortinetJobNames;
		}
		else if(companyName == "Akamai"){
			String akamaiJobNames[] = {"CDN Edge Architect", "Web Security Specialist", "Cloud Computing Lead", "Network Infrastructure Eng", "Global Sales Executive", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return akamaiJobNames;
		}
		else if(companyName == "VMware"){
			String vmwareJobNames[] = {"Virtualization Architect", "vSphere Product Lead", "Tanzu Cloud Developer", "NSX Network Engineer", "Global Sales Operations", "Technical Support Lead", "Product Marketing Mgr", "Customer Success Architect", "Software Engineer", "UX Designer", "Data Scientist", "Legal Counsel", "Financial Analyst", "Brand Designer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer"};
			return vmwareJobNames;
		}
		else if(companyName == "NetApp"){
			String netAppJobNames[] = {"Storage Systems Architect", "Cloud Data Specialist", "ONTAP Software Engineer", "Hybrid Cloud Lead", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst"};
			return netAppJobNames;
		}
		else if(companyName == "Juniper Networks"){
			String juniperJobNames[] = {"Mist AI Solutions Lead", "Network Protocol Engineer", "Cloud Metro Architect", "Global Sales Executive", "Technical Support Lead", "Product Marketing Mgr", "Security Specialist", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager", "Hardware Engineer"};
			return juniperJobNames;
		}
		else if(companyName == "F5 Networks"){
			String f5JobNames[] = {"Application Delivery Lead", "Multi-Cloud Security Eng", "BIG-IP Specialist", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst", "Traffic Management Eng"};
			return f5JobNames;
		}
		else if(companyName == "Check Point"){
			String checkPointJobNames[] = {"Harmony Security Lead", "CloudGuard Architect", "Threat Prevention Expert", "Global Sales Executive", "Technical Support Lead", "Product Marketing Mgr", "Security Specialist", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager", "Malware Researcher"};
			return checkPointJobNames;
		}
		else if(companyName == "DocuSign"){
			String docuSignJobNames[] = {"eSignature Product Lead", "CLM Solutions Architect", "Agreement Cloud Expert", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst", "API Integration Lead"};
			return docuSignJobNames;
		}
		else if(companyName == "Box"){
			String boxJobNames[] = {"Content Cloud Architect", "Enterprise Storage Specialist", "Security Compliance Lead", "Governance Product Manager", "API Developer Advocate", "Global Sales Engineer", "Technical Support Lead", "Cloud Infrastructure Eng", "Data Privacy Counsel", "Strategic Account Exec", "Backend Systems Lead", "Frontend Web Developer", "User Research Lead", "Brand Marketing Manager", "Customer Success Architect", "Internal Tools Dev", "Systems Administrator", "Recruiting Partner", "Financial Analyst", "Legal Operations Lead"};
			return boxJobNames;
		}
		else if(companyName == "Miro"){
			String miroJobNames[] = {"Visual Collaboration Lead", "Whiteboard Product Manager", "Growth Engineer", "Platform Ecosystem Lead", "Strategic Partnership Mgr", "User Experience Designer", "Global Sales Operations", "Technical Support Specialist", "Community Manager", "Customer Success Lead", "Content Strategist", "Brand Designer", "Data Scientist", "Software Engineer", "Systems Architect", "Legal Counsel", "Product Marketing Lead", "Internal Communications", "Recruiter", "Office Experience Manager"};
			return miroJobNames;
		}
		else if(companyName == "Asana"){
			String asanaJobNames[] = {"Work Management Strategist", "Productivity Lead", "Enterprise Growth Manager", "Platform Security Lead", "Global Sales Executive", "Technical Support Eng", "Software Engineer", "UX Product Designer", "Data Science Manager", "Marketing Manager", "Brand Strategist", "Account Executive", "Customer Success Associate", "Implementation Specialist", "Security Engineer", "Internal Tools Dev", "Legal Counsel", "Financial Analyst", "Recruiter", "Workflow Designer"};
			return asanaJobNames;
		}
		else if(companyName == "Monday.com"){
			String mondayJobNames[] = {"OS Platform Architect", "Workflow Automation Specialist", "Solutions Engineer", "Channel Partner Lead", "Global Marketing Manager", "Technical Support Lead", "Product Designer", "Data Analyst", "Strategic Account Exec", "Customer Success Manager", "Full Stack Developer", "Backend Lead", "Security Analyst", "Legal Counsel", "Finance Controller", "HR Business Partner", "Brand Designer", "Sales Operations", "Internal Systems Eng", "DevOps Engineer"};
			return mondayJobNames;
		}
		else if(companyName == "Lyft"){
			String lyftJobNames[] = {"Rideshare Ops Manager", "Fleet Management Lead", "Autonomous Safety Eng", "Driver Experience Designer", "Transit Policy Lead", "Mapping Data Scientist", "Payments Fraud Analyst", "Growth Marketing Lead", "Strategic Finance Analyst", "Mobile iOS Engineer", "Backend Systems Architect", "Marketplace Pricing Lead", "Brand Marketing Manager", "Customer Support Systems", "Legal Regulatory Counsel", "Corporate Strategy Lead", "Software Quality Lead", "Privacy Engineer", "Systems Administrator", "Recruiter"};
			return lyftJobNames;
		}
		else if(companyName == "Stripe"){
			String stripeJobNames[] = {"Global Payments Architect", "Connect Platform Lead", "Treasury Product Manager", "Billing Systems Engineer", "Risk & Fraud Scientist", "Financial Ops Manager", "User Experience Researcher", "Strategic Account Exec", "Legal Counsel Regulatory", "Developer Relations Lead", "Backend Systems Lead", "Frontend Web Developer", "Brand Designer", "Data Science Manager", "Technical Writer", "Systems Security Eng", "Recruiting Partner", "Internal Audit Lead", "Product Marketing Mgr", "Compliance Officer"};
			return stripeJobNames;
		}
		else if(companyName == "Reddit"){
			String redditJobNames[] = {"Community Safety Lead", "Ads Product Manager", "Search & Discovery Eng", "Karma Systems Architect", "Subreddit Growth Lead", "Global Policy Manager", "Data Infrastructure Lead", "Brand Creative Director", "Mobile Android Dev", "Backend Systems Engineer", "User Research Lead", "Public Relations Mgr", "Strategic Finance Lead", "Software Quality Lead", "Legal Counsel", "Security Engineer", "Internal Tools Dev", "Recruiter", "Content Strategist", "Marketplace Lead"};
			return redditJobNames;
		}
		else if(companyName == "Roblox"){
			String robloxJobNames[] = {"Avatar Systems Lead", "Game Engine Architect", "Social Platform Manager", "Safety & Civility Lead", "Developer Relations Mgr", "Virtual Economy Scientist", "3D Graphics Programmer", "Mobile App Engineer", "Data Infrastructure Lead", "Brand Partnership Mgr", "UX Designer", "Legal Counsel", "Strategic Finance", "Product Marketing Lead", "Technical Writer", "Global Operations Lead", "Security Engineer", "Recruiter", "Systems Admin", "Internal Audit"};
			return robloxJobNames;
		}
		else if(companyName == "Twitch"){
			String twitchJobNames[] = {"Creator Success Lead", "Live Streaming Engineer", "Community Safety Mod", "eSports Partnership Mgr", "VOD Infrastructure Lead", "Ad Experience Designer", "Broadcast Tech Specialist", "Chat Feature Developer", "Monetization Strategist", "Global Events Manager", "Brand Creative Lead", "Data Science Analyst", "Mobile iOS Engineer", "Backend Systems Lead", "Trust & Safety Analyst", "Product Marketing Mgr", "Extension Platform Lead", "Strategic Account Exec", "Content Programming Mgr", "Software Quality Lead"};
			return twitchJobNames;
		}
		else if(companyName == "Etsy"){
			String etsyJobNames[] = {"Seller Growth Manager", "Search & Discovery Lead", "Handmade Policy Expert", "Payments Risk Analyst", "Sustainability Lead", "Global Marketing Manager", "Machine Learning Eng", "Product Designer", "Data Infrastructure Lead", "Brand Strategist", "Mobile Android Dev", "Backend Engineer", "User Research Lead", "Strategic Finance Lead", "Customer Support Systems", "Legal Counsel IP", "Cloud Platform Engineer", "Inventory Systems Lead", "Community Manager", "Talent Acquisition"};
			return etsyJobNames;
		}
		else if(companyName == "eBay"){
			String ebayJobNames[] = {"Marketplace Trust Lead", "Authentication Specialist", "Global Shipping Manager", "Ad Tech Solutions Lead", "Search Relevance Engineer", "Product Manager Payments", "Customer Experience Lead", "Strategic Partnership Mgr", "Brand Marketing Director", "Data Science Researcher", "Backend Systems Arch", "Mobile App Developer", "Legal Regulatory Counsel", "Corporate Strategy Lead", "Software Quality Lead", "Privacy Engineer", "Systems Administrator", "Recruiter", "Financial Analyst", "UX Researcher"};
			return ebayJobNames;
		}
		else if(companyName == "Zillow"){
			String zillowJobNames[] = {"Real Estate Data Analyst", "Premier Agent Lead", "Mortgage Solutions Arch", "Housing Trends Researcher", "Zestimate Algorithm Eng", "Product Designer", "Mobile iOS Developer", "Strategic Sales Exec", "Customer Success Manager", "Brand Marketing Lead", "Data Integrity Engineer", "Cloud Infrastructure Lead", "Legal Counsel Real Estate", "Finance Systems Lead", "Technical Writer", "Internal Tools Dev", "Recruiter", "Public Relations Mgr", "Backend Developer", "Marketplace Lead"};
			return zillowJobNames;
		}
		else if(companyName == "Expedia"){
			String expediaJobNames[] = {"Travel Booking Lead", "Lodging Partner Manager", "Air Supply Strategist", "Vrbo Growth Manager", "Global Marketing Director", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return expediaJobNames;
		}
		else if(companyName == "Booking.com"){
			String bookingJobNames[] = {"Accommodation Partner Mgr", "Travel Fintech Lead", "Strategic Pricing Analyst", "Connectivity Engineer", "Global Sales Executive", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return bookingJobNames;
		}
		else if(companyName == "DraftKings"){
			String draftKingsJobNames[] = {"Sportsbook Product Lead", "Gaming Compliance Mgr", "Daily Fantasy Strategist", "Fraud Prevention Lead", "Global Sales Manager", "Technical Support Eng", "Cloud Security Lead", "Product Marketing Manager", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst"};
			return draftKingsJobNames;
		}
		else if(companyName == "Roku"){
			String rokuJobNames[] = {"Streaming Platform Eng", "Ad Insertion Specialist", "Hardware Product Manager", "Roku Channel Content Mgr", "Global Sales Operations", "Technical Support Lead", "Product Marketing Mgr", "Customer Success Architect", "Software Engineer", "UX Designer", "Data Scientist", "Legal Counsel", "Financial Analyst", "Brand Designer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer"};
			return rokuJobNames;
		}
		else if(companyName == "Yelp"){
			String yelpJobNames[] = {"Local Business Strategist", "Review Integrity Lead", "Ad Sales Executive", "Community Manager", "Global Marketing Manager", "Technical Support Lead", "Product Designer", "Data Analyst", "Strategic Account Exec", "Customer Success Manager", "Full Stack Developer", "Backend Lead", "Security Analyst", "Legal Counsel", "Finance Controller", "HR Business Partner", "Brand Designer", "Sales Operations", "Internal Systems Eng", "DevOps Engineer"};
			return yelpJobNames;
		}
		else if(companyName == "SquareSpace"){
			String squareSpaceJobNames[] = {"Website Design Lead", "E-commerce Specialist", "Creative Tool Developer", "Customer Success Coach", "Global Marketing Manager", "Technical Support Lead", "Product Designer", "Data Analyst", "Strategic Account Exec", "Customer Success Manager", "Full Stack Developer", "Backend Lead", "Security Analyst", "Legal Counsel", "Finance Controller", "HR Business Partner", "Brand Designer", "Sales Operations", "Internal Systems Eng", "DevOps Engineer"};
			return squareSpaceJobNames;
		}
		else if(companyName == "Wix"){
			String wixJobNames[] = {"Editor X Platform Lead", "Web Design Specialist", "Product Manager SEO", "Customer Success Lead", "Global Sales Operations", "Technical Support Lead", "Software Engineer", "UX Product Designer", "Data Science Manager", "Marketing Manager", "Brand Strategist", "Account Executive", "Customer Success Associate", "Implementation Specialist", "Security Engineer", "Internal Tools Dev", "Legal Counsel", "Financial Analyst", "Recruiter", "Office Experience Mgr"};
			return wixJobNames;
		}
		else if(companyName == "Figma"){
			String figmaJobNames[] = {"Design Tool Architect", "FigJam Product Lead", "Community Advocate", "Systems Engineer", "Global Sales Executive", "Technical Support Lead", "Product Marketing Manager", "Data Privacy Counsel", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return figmaJobNames;
		}
		else if(companyName == "SAP"){
			String sapJobNames[] = {"S/4HANA Solutions Lead", "ABAP Developer Specialist", "Business Technology Platform", "Global Channel Manager", "Technical Support Engineer", "Product Manager", "Enterprise Architect", "Software QA Engineer", "Strategic Account Exec", "Security Analyst", "Marketing Coordinator", "UX Designer", "Data Integrity Lead", "Legal Counsel", "Finance Systems Mgr", "Customer Success Mgr", "Systems Administrator", "Recruiter", "Technical Writer", "Field Engineer"};
			return sapJobNames;
		}
		else if(companyName == "Qualcomm"){
			String qualcommJobNames[] = {"Snapdragon Systems Arch", "5G Modem Firmware Eng", "Wireless Protocol Expert", "RF Circuit Design Lead", "Global Sales Executive", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return qualcommJobNames;
		}
		else if(companyName == "AMD"){
			String amdJobNames[] = {"Ryzen Processor Architect", "Radeon Graphics Engineer", "EPYC Server Specialist", "GPU Firmware Developer", "Global Sales Executive", "Technical Support Lead", "Product Marketing Mgr", "Security Specialist", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return amdJobNames;
		}
		else if(companyName == "Sony"){
			String sonyJobNames[] = {"PlayStation Hardware Eng", "Sensor Technology Lead", "Imaging Systems Architect", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst"};
			return sonyJobNames;
		}
		else if(companyName == "Nintendo"){
			String nintendoJobNames[] = {"Switch Platform Developer", "Game Design Specialist", "First-Party Content Mgr", "Global Sales Executive", "Technical Support Lead", "Product Marketing Mgr", "Security Specialist", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return nintendoJobNames;
		}
		else if(companyName == "Visa"){
			String visaJobNames[] = {"Global Head of Fraud", "Network Reliability Eng", "Payment Systems Architect", "Crypto Product Manager", "Merchant Sales Executive", "Digital Wallet Lead", "Risk Data Scientist", "Tokenization Specialist", "Legal Counsel Regulatory", "Financial Analyst", "Cybersecurity Architect", "Brand Marketing Mgr", "UX Designer", "Software Engineer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer"};
			return visaJobNames;
		}
		else if(companyName == "Mastercard"){
			String mastercardJobNames[] = {"Cyber & Intelligence Lead", "Open Banking Architect", "Cross-Border Payments Eng", "Loyalty Program Manager", "Government Relations Lead", "Data Science Researcher", "Account Executive", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return mastercardJobNames;
		}
		else if(companyName == "American Express"){
			String amexJobNames[] = {"Membership Rewards Lead", "Credit Risk Analyst", "Travel & Lifestyle Mgr", "Enterprise Architect", "Global Sales Executive", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return amexJobNames;
		}
		else if(companyName == "JPMorgan Chase"){
			String jpmJobNames[] = {"Investment Banking Assoc", "Wealth Management Advisor", "Blockchain Lead (Onyx)", "Quantitative Analyst", "Cybersecurity Architect", "Global Sales Operations", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Data Scientist", "Legal Counsel", "Financial Analyst", "Brand Designer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer"};
			return jpmJobNames;
		}
		else if(companyName == "Goldman Sachs"){
			String goldmanJobNames[] = {"Asset Management Analyst", "Equity Research Assoc", "Consumer Banking Lead", "Financial Engineering Eng", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst"};
			return goldmanJobNames;
		}
		else if(companyName == "Boeing"){
			String boeingJobNames[] = {"Aerospace Engineer", "Flight Systems Architect", "Avionics Software Dev", "Defense Systems Lead", "Global Supply Chain Mgr", "Technical Support Lead", "Product Marketing Mgr", "Security Specialist", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager", "Structural Engineer"};
			return boeingJobNames;
		}
		else if(companyName == "Airbus"){
			String airbusJobNames[] = {"Aircraft Design Lead", "Propulsion Engineer", "Digital Factory Architect", "Flight Test Specialist", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst", "Safety Engineer"};
			return airbusJobNames;
		}
		else if(companyName == "Accenture"){
			String accentureJobNames[] = {"Digital Transformation Lead", "Cloud Strategy Consultant", "AI Implementation Expert", "Global Delivery Manager", "Technical Support Lead", "Product Marketing Mgr", "Security Specialist", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager", "Business Analyst"};
			return accentureJobNames;
		}
		else if(companyName == "Deloitte"){
			String deloitteJobNames[] = {"Audit & Assurance Lead", "Risk Advisory Consultant", "Tax Strategy Specialist", "Cyber Risk Architect", "Global Sales Executive", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return deloitteJobNames;
		}
		else if(companyName == "PwC"){
			String pwcJobNames[] = {"Consulting Strategy Lead", "Tax Reporting Specialist", "Deals Advisory Manager", "Governance Risk Lead", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst", "Accounting Lead"};
			return pwcJobNames;
		}
		else if(companyName == "Nike"){
			String nikeJobNames[] = {"Sport Research Scientist", "Footwear Product Designer", "Digital Apparel Lead", "Global Supply Chain Mgr", "E-commerce Platform Eng", "Brand Marketing Manager", "Consumer Insights Analyst", "Retail Experience Lead", "Sustainability Coordinator", "Material Innovation Lead", "Mobile App Developer", "Data Scientist (Demand)", "Legal Counsel IP", "Product Marketing Mgr", "UX Designer", "Software Engineer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Financial Controller"};
			return nikeJobNames;
		}
		else if(companyName == "Disney"){
			String disneyJobNames[] = {"Imagineering Lead", "Disney+ Product Manager", "Animation Technical Dir", "Park Operations Manager", "Content Strategy Lead", "Global Sales Executive", "Technical Support Lead", "Streaming Platform Eng", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return disneyJobNames;
		}
		else if(companyName == "Coca-Cola"){
			String cokeJobNames[] = {"Beverage Scientist", "Global Marketing Director", "Supply Chain Strategist", "Sustainability Lead", "Brand Growth Manager", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return cokeJobNames;
		}
		else if(companyName == "Walmart"){
			String walmartJobNames[] = {"Supply Chain Architect", "Retail Tech Lead", "E-commerce Product Mgr", "Global Sourcing Manager", "Sustainability Director", "Technical Support Lead", "Software Engineer", "UX Designer", "Data Scientist", "Legal Counsel", "Financial Analyst", "Brand Designer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer", "Inventory Systems Lead", "Merchant Manager"};
			return walmartJobNames;
		}
		else if(companyName == "SpaceX"){
			String spacexJobNames[] = {"Aerospace Engineer", "Starlink Network Arch", "Propulsion Technician", "Launch Operations Lead", "Guidance & Control Eng", "Mission Manager", "Satellite Software Dev", "Hardware Validation Eng", "Global Sales Manager", "Technical Support Lead", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Security Analyst"};
			return spacexJobNames;
		}
		else if(companyName == "McDonalds"){
			String mcdJobNames[] = {"Digital Transformation Lead", "Global Supply Chain Mgr", "Food Safety Specialist", "Franchise Operations Lead", "Menu Innovation Chef", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return mcdJobNames;
		}
		else if(companyName == "Target"){
			String targetJobNames[] = {"Store Experience Designer", "Supply Chain Analyst", "Private Label Product Mgr", "E-commerce Strategist", "Brand Marketing Manager", "Technical Support Lead", "Software Engineer", "UX Designer", "Data Scientist", "Legal Counsel", "Financial Analyst", "Brand Designer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer", "Inventory Systems Lead", "Merchant Manager"};
			return targetJobNames;
		}
		else if(companyName == "Starbucks"){
			String starbucksJobNames[] = {"Retail Ops Strategist", "Sustainability Specialist", "Mobile App Product Mgr", "Coffee Sourcing Lead", "Supply Chain Manager", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return starbucksJobNames;
		}
		else if(companyName == "Ford"){
			String fordJobNames[] = {"EV Systems Architect", "Connectivity Engineer", "Vehicle Dynamics Lead", "Global Supply Chain Mgr", "Manufacturing Strategist", "Technical Support Lead", "Product Marketing Mgr", "Security Specialist", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return fordJobNames;
		}
		else if(companyName == "Johnson & Johnson"){
			String jnjJobNames[] = {"R&D Biomedical Engineer", "Clinical Research Assoc", "Pharmaceutical Sales Rep", "Global Services Specialist", "Quality Control Inspector", "Regulatory Affairs Mgr", "Supply Chain Strategist", "Medical Science Liaison", "Data Analyst Healthcare", "Microbiology Scientist", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Manufacturing Operator"};
			return jnjJobNames;
		}
		else if(companyName == "Pfizer"){
			String pfizerJobNames[] = {"Vaccine Research Scientist", "Senior Regulatory Assoc", "Clinical Database Programmer", "Medical Safety Director", "Global Therapeutic Lead", "Process Validation Eng", "Pharmaceutical Sales Rep", "Supply Chain Specialist", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Laboratory Technician"};
			return pfizerJobNames;
		}
		else if(companyName == "Merck"){
			String merckJobNames[] = {"Bioprocess Engineer", "Clinical Trial Manager", "Pharmacovigilance Lead", "Global Health Specialist", "E-discovery Analyst", "Medical Affairs Manager", "Chemical Operator", "Quality Assurance Spec", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return merckJobNames;
		}
		else if(companyName == "Novartis"){
			String novartisJobNames[] = {"Gene Therapy Scientist", "Head of Data Science", "Biologist", "Clinical Operations Lead", "Market Access Manager", "Public Affairs Lead", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager", "Audit & Finance Lead", "Facilities Manager"};
			return novartisJobNames;
		}
		else if(companyName == "Roche"){
			String rocheJobNames[] = {"Diagnostics Technician", "Molecular Biology Lead", "Clinical Associate", "Field Service Engineer", "Global Procurement Mgr", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager", "Laboratory Assistant"};
			return rocheJobNames;
		}
		else if(companyName == "AstraZeneca"){
			String azJobNames[] = {"Oncology Franchise Head", "Digital Excellence Dir", "Clinical Writing Mgr", "Corporate Development Assoc", "CVRM Sales Specialist", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return azJobNames;
		}
		else if(companyName == "Sanofi"){
			String sanofiJobNames[] = {"Immunology Medical Lead", "Rare Disease Specialist", "Industrial Ops Manager", "Consumer Healthcare Mgr", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst"};
			return sanofiJobNames;
		}
		else if(companyName == "AbbVie"){
			String abbvieJobNames[] = {"Aesthetics Marketing Mgr", "Neuroscience Researcher", "Study Project Manager", "Medical Science Liaison", "Global Supply Chain Lead", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return abbvieJobNames;
		}
		else if(companyName == "GlaxoSmithKline"){
			String gskJobNames[] = {"Respiratory Research Lead", "Global Health Program Mgr", "Packaging Technician", "Biological Technician", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst"};
			return gskJobNames;
		}
		else if(companyName == "Bristol Myers Squibb"){
			String bmsJobNames[] = {"Hematology Product Lead", "Cell Therapy Specialist", "Clinical Research Assoc", "Medical Representative", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst"};
			return bmsJobNames;
		}
		else if(companyName == "Toyota"){
			String toyotaJobNames[] = {"Hybrid Engine Specialist", "Production System Lead", "Connected Tech Architect", "Chassis Design Engineer", "Hydrogen Fuel Cell Researcher", "Global Supply Chain Mgr", "Quality Assurance Lead", "Dealer Operations Manager", "Vehicle Safety Tech", "Manufacturing Robotics Eng", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Materials Scientist"};
			return toyotaJobNames;
		}
		else if(companyName == "General Motors"){
			String gmJobNames[] = {"EV Propulsion Engineer", "Ultium Battery Specialist", "Cruise Autonomous Lead", "Vehicle Dynamics Engineer", "Connectivity Platform Mgr", "Global Procurement Lead", "Manufacturing Supervisor", "Safety Systems Engineer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return gmJobNames;
		}
		else if(companyName == "Siemens"){
			String siemensJobNames[] = {"Smart Grid Architect", "Industrial Automation Eng", "Digital Twin Specialist", "Medical Imaging Researcher", "Mobility Systems Lead", "Energy Transition Advisor", "PLM Software Developer", "Field Service Engineer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Cybersecurity Specialist"};
			return siemensJobNames;
		}
		else if(companyName == "General Electric"){
			String geJobNames[] = {"Renewable Energy Lead", "Aviation Engine Designer", "Gas Turbine Specialist", "Grid Modernization Eng", "Healthcare Systems Arch", "Additive Manufacturing Lead", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Customer Success Manager"};
			return geJobNames;
		}
		else if(companyName == "Honeywell"){
			String honeywellJobNames[] = {"Aerospace Systems Lead", "Building Automation Eng", "Performance Materials Sci", "Safety & Productivity Lead", "Control Systems Designer", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Hardware Test Engineer", "Chemical Engineer"};
			return honeywellJobNames;
		}
		else if(companyName == "Caterpillar"){
			String catJobNames[] = {"Heavy Equipment Designer", "Autonomous Mining Lead", "Diesel Engine Specialist", "Drivetrain Engineer", "Global Logistics Manager", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Hydraulics Engineer", "Manufacturing Lead"};
			return catJobNames;
		}
		else if(companyName == "Lockheed Martin"){
			String lockheedJobNames[] = {"Systems Integration Lead", "Aeronautical Engineer", "Cyber Intelligence Analyst", "Space Systems Architect", "Missile Defense Specialist", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Radar Systems Engineer"};
			return lockheedJobNames;
		}
		else if(companyName == "Northrop Grumman"){
			String northropJobNames[] = {"Payload Systems Engineer", "Digital Signal Processing", "Autonomous Systems Lead", "Aerospace Structures Eng", "Global Supply Chain Mgr", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Electronics Engineer", "Network Architect"};
			return northropJobNames;
		}
		else if(companyName == "3M"){
			String threeMJobNames[] = {"Abrasives Product Lead", "Adhesives Research Sci", "Industrial Safety Spec", "Healthcare Solutions Mgr", "Global Supply Chain Mgr", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Chemical Lab Tech", "Product Safety Lead"};
			return threeMJobNames;
		}
		else if(companyName == "John Deere"){
			String johnDeereJobNames[] = {"Precision Ag Specialist", "Autonomous Tractor Lead", "Hydraulic Systems Eng", "Crop Care Product Mgr", "Global Supply Chain Mgr", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Embedded Systems Dev", "Manufacturing Eng"};
			return johnDeereJobNames;
		}
		else if(companyName == "FedEx"){
			String fedexJobNames[] = {"Global Logistics Ops Mgr", "Aircraft Maintenance Eng", "Package Routing Architect", "Supply Chain Analyst", "Courier Operations Lead", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Transportation Analyst"};
			return fedexJobNames;
		}
		else if(companyName == "UPS"){
			String upsJobNames[] = {"Fleet Sustainability Lead", "Industrial Engineer Ops", "Logistics Solutions Arch", "Customs Brokerage Mgr", "Global Supply Chain Lead", "Technical Support Lead", "Product Marketing Mgr", "Security Specialist", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Warehouse Systems Eng"};
			return upsJobNames;
		}
		else if(companyName == "DHL"){
			String dhlJobNames[] = {"Freight Forwarding Spec", "Express Operations Mgr", "Supply Chain Consultant", "E-commerce Logistics Lead", "Global Sales Executive", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "International Trade Spec"};
			return dhlJobNames;
		}
		else if(companyName == "Home Depot"){
			String homeDepotJobNames[] = {"Supply Chain Product Mgr", "Merchandising Strategist", "Retail Tech Architect", "Home Services Lead", "Global Sourcing Manager", "Technical Support Lead", "Software Engineer", "UX Designer", "Data Scientist", "Legal Counsel", "Financial Analyst", "Brand Designer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer", "Inventory Systems Lead", "Store Operations Mgr"};
			return homeDepotJobNames;
		}
		else if(companyName == "Costco"){
			String costcoJobNames[] = {"Warehouse General Mgr", "Buying & Merchandising", "Supply Chain Logistics", "E-commerce Lead", "Global Sales Operations", "Technical Support Lead", "Product Marketing Mgr", "Cybersecurity Specialist", "UX Designer", "Data Science Manager", "Legal Counsel", "Financial Analyst", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer", "Inventory Analyst", "Membership Lead"};
			return costcoJobNames;
		}
		else if(companyName == "CVS Health"){
			String cvsJobNames[] = {"Pharmacy Operations Mgr", "Clinical Care Specialist", "Retail Health Strategist", "Aetna Insurance Lead", "Global Supply Chain Mgr", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Health Data Analyst"};
			return cvsJobNames;
		}
		else if(companyName == "Walgreens"){
			String walgreensJobNames[] = {"Health Services Manager", "Pharmacy Compliance Lead", "Retail Experience Designer", "Supply Chain Planner", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst"};
			return walgreensJobNames;
		}
		else if(companyName == "Lowe's"){
			String lowesJobNames[] = {"Store Transformation Lead", "Merchandise Planner", "Supply Chain Ops Mgr", "Digital Product Manager", "Global Sales Executive", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Inventory Specialist"};
			return lowesJobNames;
		}
		else if(companyName == "Best Buy"){
			String bestBuyJobNames[] = {"Geek Squad Service Lead", "Tech Category Manager", "Supply Chain Analyst", "Retail Experience Mgr", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst"};
			return bestBuyJobNames;
		}
		else if(companyName == "Shell"){
			String shellJobNames[] = {"Renewable Energy Eng", "Petroleum Geologist", "Supply Chain Strategist", "Trading & Supply Lead", "Global Sales Executive", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Sustainability Lead"};
			return shellJobNames;
		}
		else if(companyName == "Verizon"){
			String verizonJobNames[] = {"Network Infrastructure Eng", "5G Solutions Architect", "Fiber Optic Specialist", "Retail Sales Associate", "Customer Service Lead", "Global Supply Chain Mgr", "Technical Support Eng", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Cybersecurity Analyst", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst"};
			return verizonJobNames;
		}
		else if(companyName == "AT&T"){
			String attJobNames[] = {"Wireless Network Lead", "Satellite Comm Engineer", "Fiber Deployment Manager", "Enterprise Sales Exec", "Global Operations Mgr", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Data Scientist", "Legal Counsel", "Financial Analyst", "Brand Designer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer", "Broadband Technician"};
			return attJobNames;
		}
		else if(companyName == "T-Mobile"){
			String tmobileJobNames[] = {"Mobile Network Architect", "Customer Experience Lead", "Retail District Manager", "Spectrum Strategy Lead", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst"};
			return tmobileJobNames;
		}
		else if(companyName == "Comcast"){
			String comcastJobNames[] = {"Xfinity Product Manager", "Cable Network Engineer", "Customer Experience Dir", "Advertising Sales Lead", "Global Supply Chain Mgr", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Network Security Eng"};
			return comcastJobNames;
		}
		else if(companyName == "Charter Communications"){
			String charterJobNames[] = {"Spectrum Sales Manager", "Broadband Engineer", "Customer Operations Lead", "Field Technician Mgr", "Global Supply Chain Mgr", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Data Scientist", "Legal Counsel", "Financial Analyst", "Brand Designer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer", "Inventory Manager"};
			return charterJobNames;
		}
		else if(companyName == "Paramount Global"){
			String paramountJobNames[] = {"Streaming Product Lead", "Content Distribution Mgr", "Film Production Assoc", "Ad Sales Executive", "Global Marketing Manager", "Technical Support Lead", "Product Designer", "Data Analyst", "Strategic Account Exec", "Customer Success Manager", "Full Stack Developer", "Backend Lead", "Security Analyst", "Legal Counsel", "Finance Controller", "HR Business Partner", "Brand Designer", "Sales Operations", "Internal Systems Eng", "Creative Director"};
			return paramountJobNames;
		}
		else if(companyName == "Warner Bros. Discovery"){
			String wbdJobNames[] = {"HBO Max Product Manager", "Content Strategy Lead", "Theatrical Marketing Mgr", "Digital Ad Sales Lead", "Global Supply Chain Mgr", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Games Producer"};
			return wbdJobNames;
		}
		else if(companyName == "Fox Corporation"){
			String foxJobNames[] = {"Broadcast Engineer", "News Production Lead", "Ad Sales Strategist", "Digital Media Manager", "Global Sales Executive", "Technical Support Lead", "Product Marketing Manager", "Data Privacy Counsel", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Journalist"};
			return foxJobNames;
		}
		else if(companyName == "News Corp"){
			String newsCorpJobNames[] = {"Editorial Strategy Lead", "Circulation Manager", "Digital Advertising Mgr", "Global Supply Chain Mgr", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Data Scientist", "Legal Counsel", "Financial Analyst", "Brand Designer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer", "Journalist", "Content Editor"};
			return newsCorpJobNames;
		}
		else if(companyName == "The New York Times"){
			String nytJobNames[] = {"Investigative Journalist", "Digital Product Manager", "Subscription Growth Lead", "Data Visualization Spec", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst"};
			return nytJobNames;
		}
		else if(companyName == "Procter & Gamble"){
			String pgJobNames[] = {"Brand Management Lead", "Supply Chain Innovation", "Product Research Scientist", "Fabric Care Specialist", "Grooming Dept Manager", "Global Sales Executive", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Manufacturing Engineer", "Consumer Insights Lead", "Chemical Engineer"};
			return pgJobNames;
		}
		else if(companyName == "L'Oreal"){
			String lorealJobNames[] = {"Beauty Tech Specialist", "Digital Marketing Lead", "Retail Design Manager", "Scientific Director", "Global Supply Chain Mgr", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Product Safety Lead"};
			return lorealJobNames;
		}
		else if(companyName == "Estée Lauder"){
			String esteeJobNames[] = {"Global Brand President", "Luxury Retail Manager", "Skincare Researcher", "Fragrance Marketing Lead", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst"};
			return esteeJobNames;
		}
		else if(companyName == "Unilever"){
			String unileverJobNames[] = {"Sustainability Director", "Food Scientist", "Global Logistics Lead", "Customer Development Mgr", "Supply Chain Analyst", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Category Manager"};
			return unileverJobNames;
		}
		else if(companyName == "Nestlé"){
			String nestleJobNames[] = {"Nutrition Specialist", "Supply Chain Strategist", "Factory Manager", "Coffee Operations Lead", "Global Marketing Manager", "Technical Support Lead", "Product Designer", "Data Analyst", "Strategic Account Exec", "Customer Success Manager", "Full Stack Developer", "Backend Lead", "Security Analyst", "Legal Counsel", "Finance Controller", "HR Business Partner", "Brand Designer", "Sales Operations", "Internal Systems Eng", "Procurement Lead"};
			return nestleJobNames;
		}
		else if(companyName == "PepsiCo"){
			String pepsicoJobNames[] = {"R&D Food Scientist", "Global Supply Chain Lead", "Franchise Manager", "Marketing Strategy Lead", "Sustainability Coordinator", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Data Scientist", "Legal Counsel", "Financial Analyst", "Brand Designer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer", "Logistics Planner"};
			return pepsicoJobNames;
		}
		else if(companyName == "Louis Vuitton"){
			String lvJobNames[] = {"Maison Manager", "Visual Merchandiser", "Leather Goods Designer", "High Jewelry Specialist", "Global Sales Executive", "Technical Support Lead", "Product Marketing Manager", "Data Privacy Counsel", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Events Coordinator"};
			return lvJobNames;
		}
		else if(companyName == "Hermès"){
			String hermesJobNames[] = {"Artisanal Craftsmanship Lead", "Boutique Director", "Textile Designer", "Leather Workshop Mgr", "Global Supply Chain Mgr", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Data Scientist", "Legal Counsel", "Financial Analyst", "Brand Designer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer", "Quality Control Lead"};
			return hermesJobNames;
		}
		else if(companyName == "Chanel"){
			String chanelJobNames[] = {"Fashion Division Lead", "Fine Jewelry Consultant", "Art Director", "Boutique Experience Mgr", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst"};
			return chanelJobNames;
		}
		else if(companyName == "KPMG"){
			String kpmgJobNames[] = {"Audit Associate", "Tax Advisory Consultant", "Deal Advisory Manager", "Risk Consulting Lead", "Global Strategy Associate", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Management Consultant"};
			return kpmgJobNames;
		}
		else if(companyName == "EY"){
			String eyJobNames[] = {"Assurance Services Lead", "Transaction Advisory Mgr", "Climate Change Consultant", "Forensic Tech Analyst", "Global Sales Executive", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Business Tax Specialist"};
			return eyJobNames;
		}
		else if(companyName == "McKinsey"){
			String mckinseyJobNames[] = {"Management Consultant", "Business Analyst", "Engagement Manager", "Implementation Coach", "Global Research Assoc", "Technical Support Lead", "Product Designer", "Data Scientist", "Strategic Account Exec", "Customer Success Manager", "Full Stack Developer", "Backend Lead", "Security Analyst", "Legal Counsel", "Finance Controller", "HR Business Partner", "Brand Designer", "Sales Operations", "Internal Systems Eng", "Associate Partner"};
			return mckinseyJobNames;
		}
		else if(companyName == "Boston Consulting Group"){
			String bcgJobNames[] = {"Strategic Consultant", "Project Leader", "Case Team Assistant", "BCG Gamma Data Scientist", "Global Marketing Manager", "Technical Support Lead", "Product Designer", "Data Analyst", "Strategic Account Exec", "Customer Success Manager", "Full Stack Developer", "Backend Lead", "Security Analyst", "Legal Counsel", "Finance Controller", "HR Business Partner", "Brand Designer", "Sales Operations", "Internal Systems Eng", "Managing Director"};
			return bcgJobNames;
		}
		else if(companyName == "Bain & Company"){
			String bainJobNames[] = {"Strategy Consultant", "Private Equity Analyst", "Case Team Leader", "Global Operations Mgr", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Data Scientist", "Legal Counsel", "Financial Analyst", "Brand Designer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer", "Knowledge Specialist", "Practice Area Manager"};
			return bainJobNames;
		}
		else if(companyName == "Morgan Stanley"){
			String msJobNames[] = {"Wealth Management Assoc", "Investment Banking Analyst", "Equity Research Lead", "Global Tech Specialist", "Technical Support Lead", "Product Marketing Manager", "Data Privacy Counsel", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Risk Management Lead", "Compliance Officer"};
			return msJobNames;
		}
		else if(companyName == "Bank of America"){
			String boaJobNames[] = {"Consumer Banking Manager", "Merrill Lynch Advisor", "Global Markets Analyst", "Corporate Credit Lead", "Global Supply Chain Mgr", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Data Scientist", "Legal Counsel", "Financial Analyst", "Brand Designer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer", "Relationship Manager"};
			return boaJobNames;
		}
		else if(companyName == "Citigroup"){
			String citiJobNames[] = {"Institutional Clients Mgr", "Treasury Solutions Lead", "Global Cards Strategist", "Retail Banking Head", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst"};
			return citiJobNames;
		}
		else if(companyName == "Wells Fargo"){
			String wellsJobNames[] = {"Mortgage Lending Lead", "Commercial Banking Mgr", "Personal Banker", "Risk Compliance Officer", "Global Sales Executive", "Technical Support Lead", "Product Marketing Mgr", "Data Privacy Officer", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Wealth Sales Lead"};
			return wellsJobNames;
		}
		else if(companyName == "BlackRock"){
			String blackrockJobNames[] = {"Aladdin Product Manager", "Portfolio Manager", "iShares Strategist", "Institutional Sales Lead", "Global Operations Mgr", "Technical Support Lead", "Product Designer", "Data Analyst", "Strategic Account Exec", "Customer Success Manager", "Full Stack Developer", "Backend Lead", "Security Analyst", "Legal Counsel", "Finance Controller", "HR Business Partner", "Brand Designer", "Sales Operations", "Internal Systems Eng", "Investment Analyst"};
			return blackrockJobNames;
		}
		else if(companyName == "General Dynamics"){
			String gdJobNames[] = {"Nuclear Submarine Designer", "Tank Systems Engineer", "Combat Vehicle Architect", "IT Infrastructure Lead", "Global Supply Chain Mgr", "Technical Support Lead", "Product Marketing Mgr", "Security Specialist", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Naval Architect"};
			return gdJobNames;
		}
		else if(companyName == "Raytheon"){
			String rtxJobNames[] = {"Missile Defense Lead", "Radar Systems Engineer", "Electronic Warfare Spec", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst", "Sensors Specialist"};
			return rtxJobNames;
		}
		else if(companyName == "Tesla Energy"){
			String teslaEnergyJobNames[] = {"Powerwall Product Lead", "Megapack Systems Eng", "Solar Roof Designer", "Grid Services Manager", "Energy Storage Analyst", "Battery Chemist", "Global Sales Executive", "Technical Support Lead", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager", "Office Manager", "Electrical Engineer"};
			return teslaEnergyJobNames;
		}
		else if(companyName == "SpaceX Starlink"){
			String starlinkJobNames[] = {"Satellite Network Arch", "Phased Array Lead", "Global Deployment Mgr", "Terminal Product Designer", "User Growth Lead", "Ground Station Engineer", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter"};
			return starlinkJobNames;
		}
		else if(companyName == "Blue Origin"){
			String blueOriginJobNames[] = {"New Shepard Systems Eng", "Orbital Reef Architect", "Lunar Lander Lead", "Rocket Engine Specialist", "Global Supply Chain Mgr", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Data Scientist", "Legal Counsel", "Financial Analyst", "Brand Designer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer", "Materials Scientist"};
			return blueOriginJobNames;
		}
		else if(companyName == "SpaceX Starship"){
			String starshipJobNames[] = {"Starship Systems Lead", "Raptor Engine Engineer", "Launch Pad Architect", "Mars Mission Planner", "Heat Shield Specialist", "Propulsion Systems Tech", "Global Sales Executive", "Technical Support Lead", "Product Marketing Manager", "Data Privacy Counsel", "Software Engineer", "UX Designer", "Systems Administrator", "Strategic Partnerships", "Brand Designer", "Content Strategist", "Legal Counsel", "Financial Controller", "Recruiting Lead", "Internal Audit Manager"};
			return starshipJobNames;
		}
		else if(companyName == "Virgin Galactic"){
			String virginJobNames[] = {"Spaceline Operations Lead", "Astronaut Instructor", "Flight Test Pilot", "Spacecraft Designer", "Global Marketing Manager", "Technical Support Lead", "Product Designer", "Data Analyst", "Strategic Account Exec", "Customer Success Manager", "Full Stack Developer", "Backend Lead", "Security Analyst", "Legal Counsel", "Finance Controller", "HR Business Partner", "Brand Designer", "Sales Operations", "Internal Systems Eng", "Avionics Engineer"};
			return virginJobNames;
		}
		else if(companyName == "Rivian"){
			String rivianJobNames[] = {"EV Platform Architect", "Battery Systems Lead", "Vehicle Adventure Lead", "Adventure Gear Designer", "Global Supply Chain Mgr", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Data Scientist", "Legal Counsel", "Financial Analyst", "Brand Designer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer", "Fleet Specialist"};
			return rivianJobNames;
		}
		else if(companyName == "Lucid Motors"){
			String lucidJobNames[] = {"Electric Powertrain Eng", "Luxury Vehicle Designer", "Battery Range Specialist", "Chassis Development Lead", "Global Sales Manager", "Technical Support Eng", "Product Marketing Mgr", "Strategic Account Exec", "Software Engineer", "UX Designer", "Data Science Manager", "Legal Counsel", "Finance Systems Lead", "Customer Success Lead", "Brand Strategist", "Internal Tools Dev", "Security Analyst", "Recruiter", "Systems Engineer", "Marketing Analyst"};
			return lucidJobNames;
		}
		else if(companyName == "Western Digital"){
			String wdJobNames[] = {"HDD Systems Architect", "Flash Memory Engineer", "Data Center Storage Lead", "Firmware Core Developer", "Global Supply Chain Mgr", "Technical Support Lead", "Product Marketing Mgr", "Software Engineer", "UX Designer", "Data Scientist", "Legal Counsel", "Financial Analyst", "Brand Designer", "Systems Administrator", "Strategic Partnerships", "Recruiter", "Internal Audit Lead", "Field Marketing Mgr", "Technical Writer", "NAND Specialist"};
			return wdJobNames;
		}
		else{
			System.out.println("No such company name found in the database.");
		}
		return null;
	}
	
	static void fetchJobs(String company, String[] jobs){
		System.out.println("The jobs avaialable for "+company+" are: ");
		for(String job:jobs) System.out.println(job);
		
	}
}