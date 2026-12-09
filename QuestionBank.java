import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter; //class that allows you to write text to a file
import java.io.FileNotFoundException;
/**
 * Quiz bank for the five question quiz, with questions selected
 * using the Random class
 *
 * @author (Akshara Nair)
 * @version (12/08/2026)
 */
public class QuestionBank
{
    private ArrayList<Question> questions;
    private HashSet<Integer> used;
    private Random random;
    public QuestionBank()
    {
        questions = new ArrayList<Question>();
        used = new HashSet<Integer>();
        random = new Random();
        populate();
        loadUsedQuestions();
    }
    // adds a Question object
    public void addQuestion(Question question)
    {
        questions.add(question);
    }
    // overloaded method for adding questions
    public void addQuestion(String question, String a,
        String b, String c, String d, int answer)
    {
        String[] choices = {a, b, c, d};
        addQuestion(new Question(question, choices, answer));
    }
    public void populate()
    {
        // questions relating to international treaties/organizations
        //uses the index of the correct answer
        // q's 1-20
        /**
         * I used questions already created by the Council on
         * Foreign Relations (CFR)
         * CFR Education (for international organizations/economics questions)
         * CFR - U.S. Foreign Policy Questions (general question bank)
         * CFR - Tools of Foreign Policy (for diplomacy, sanctions, trade, 
         * and military related questions)
         */
        addQuestion(
            "What does Article 5 of the NATO treaty establish?",
            "Collective defense",
            "Mandatory economic sanctions",
            "Free trade between members",
            "A common currency", 0);

        addQuestion(
            "Which UN body can authorize binding economic sanctions?",
            "General Assembly",
            "Security Council",
            "International Court of Justice",
            "Economic and Social Council", 1);
            
        addQuestion(
            "Which institution provides financial assistance during balance-of-payments crises?",
            "WTO",
            "UNESCO",
            "International Monetary Fund",
            "International Criminal Court", 2);

        addQuestion(
            "What distinguishes the ICC from the ICJ?",
            "The ICC regulates international trade",
            "The ICC settles territorial disputes",
            "The ICJ prosecutes individual war criminals",
            "The ICC prosecutes individuals for certain international crimes", 3);

        addQuestion(
            "What is the primary purpose of the Nuclear Non-Proliferation Treaty?",
            "Prevent nuclear weapons proliferation",
            "Prohibit civilian nuclear energy",
            "Establish a global military alliance",
            "Regulate conventional arms exports", 0);

        addQuestion(
            "Which organization monitors nuclear safeguards?",
            "IMF",
            "IAEA",
            "WTO",
            "OECD", 1);

        addQuestion(
            "What is the primary function of the WTO?",
            "Provide humanitarian assistance",
            "Coordinate military alliances",
            "Administer international trade rules",
            "Regulate international migration", 2);

        addQuestion(
            "Which country is not a permanent UN Security Council member?",
            "China",
            "France",
            "United Kingdom",
            "India", 3);

        addQuestion(
            "What distinguishes the G7 from the G20?",
            "The G7 has a smaller membership",
            "The G7 is a military alliance",
            "The G20 consists exclusively of European countries",
            "The G20 regulates international criminal law", 0);

        addQuestion(
            "What is the principal objective of ASEAN?",
            "Collective nuclear deterrence",
            "Regional cooperation in Southeast Asia",
            "European economic integration",
            "Global monetary regulation", 1);

        addQuestion(
            "Which institution primarily finances long-term development projects?",
            "NATO",
            "ICC",
            "World Bank",
            "Interpol", 2);

        addQuestion(
            "What is a major function of the OECD?",
            "Conduct military operations",
            "Prosecute international crimes",
            "Issue international currencies",
            "Promote economic policy cooperation", 3);

        addQuestion(
            "What did the Maastricht Treaty establish?",
            "European Union",
            "United Nations",
            "African Union",
            "World Trade Organization", 0);

        addQuestion(
            "What is the Schengen Area primarily associated with?",
            "Military integration",
            "Reduced internal border controls",
            "Common agricultural tariffs",
            "Nuclear disarmament", 1);

        addQuestion(
            "Which organization coordinates international police cooperation?",
            "IAEA",
            "IMF",
            "Interpol",
            "UNESCO", 2);

        addQuestion(
            "What is the primary purpose of the Geneva Conventions?",
            "Regulate international banking",
            "Establish free trade zones",
            "Prevent currency manipulation",
            "Protect people affected by armed conflict", 3);

        addQuestion(
            "Which treaty governs many activities in outer space?",
            "Outer Space Treaty",
            "Treaty of Rome",
            "Treaty of Lisbon",
            "Treaty of Versailles", 0);

        addQuestion(
            "What does the Chemical Weapons Convention prohibit?",
            "Civilian chemical manufacturing",
            "Development and use of chemical weapons",
            "International trade in fertilizers",
            "Conventional military alliances", 1);

        addQuestion(
            "What does the African Union primarily promote?",
            "A global reserve currency",
            "International nuclear deterrence",
            "African regional integration and cooperation",
            "European border security", 2);

        addQuestion(
            "What does a UN Security Council veto allow a permanent member to do?",
            "Remove another permanent member",
            "Dissolve the General Assembly",
            "Appoint judges independently",
            "Block a substantive resolution", 3);
        // US foreign policy
        // q's 21-45
        addQuestion(
            "What was the central objective of the Truman Doctrine?",
            "Contain communist expansion",
            "Establish the European Union",
            "End international trade",
            "Withdraw from NATO", 0);

        addQuestion(
            "What was the purpose of the Marshall Plan?",
            "Establish a nuclear alliance",
            "Support European economic recovery",
            "Create a common European currency",
            "Finance American territorial expansion", 1);

        addQuestion(
            "Which body provides advice and consent for US treaty ratification?",
            "House of Representatives",
            "Supreme Court",
            "Senate",
            "Department of Defense", 2);

        addQuestion(
            "What is the purpose of the War Powers Resolution?",
            "Transfer military authority to the Supreme Court",
            "Eliminate congressional military funding",
            "Authorize unlimited presidential military action",
            "Limit presidential deployment of forces without congressional authorization", 3);

        addQuestion(
            "What is the primary role of the US State Department?",
            "Conduct diplomacy and foreign relations",
            "Administer domestic taxation",
            "Manage monetary policy",
            "Conduct federal criminal trials", 0);

        addQuestion(
            "Which agency primarily collects foreign intelligence?",
            "Federal Reserve",
            "CIA",
            "Environmental Protection Agency",
            "Department of Agriculture", 1);

        addQuestion(
            "What is the purpose of the National Security Council?",
            "Set federal interest rates",
            "Approve international treaties",
            "Advise the president on national security",
            "Regulate international shipping", 2);

        addQuestion(
            "What was the central idea of the Monroe Doctrine?",
            "American membership in European alliances",
            "Free trade with all colonial powers",
            "American withdrawal from the Western Hemisphere",
            "Opposition to further European colonization in the Americas", 3);

        addQuestion(
            "What does strategic ambiguity regarding Taiwan generally involve?",
            "Leaving the precise US military response uncertain",
            "Recognizing Taiwan as a NATO member",
            "Ending all economic relations with China",
            "Guaranteeing automatic military intervention", 0);

        addQuestion(
            "What was the principal purpose of the Camp David Accords?",
            "Establish NATO",
            "Advance peace between Egypt and Israel",
            "End the Korean War",
            "Create the European Union", 1);

        addQuestion(
            "What was the central purpose of the US policy of containment?",
            "Expand European colonialism",
            "Eliminate international organizations",
            "Limit the spread of Soviet influence",
            "Establish global free trade", 2);

        addQuestion(
            "Which department administers many US financial sanctions through OFAC?",
            "Department of Education",
            "Department of Agriculture",
            "Department of Interior",
            "Department of the Treasury", 3);

        addQuestion(
            "What is the purpose of foreign military financing?",
            "Help eligible foreign partners acquire defense equipment",
            "Fund domestic agricultural subsidies",
            "Regulate global interest rates",
            "Finance international tourism", 0);

        addQuestion(
            "What is the primary purpose of a US embassy?",
            "Control foreign elections",
            "Represent US diplomatic interests abroad",
            "Administer foreign criminal courts",
            "Regulate international currencies", 1);

        addQuestion(
            "What did the Taiwan Relations Act establish?",
            "Taiwanese membership in NATO",
            "Formal US recognition of Taiwanese independence",
            "A framework for unofficial US relations with Taiwan",
            "A common US-Taiwan currency", 2);

        addQuestion(
            "What was the purpose of the 1972 Shanghai Communique?",
            "Create a US-Soviet military alliance",
            "Establish the WTO",
            "End the Vietnam War immediately",
            "Advance normalization of US-China relations", 3);

        addQuestion(
            "What does the US Export-Import Bank primarily support?",
            "Financing American exports",
            "Foreign military occupations",
            "Domestic monetary policy",
            "International criminal investigations", 0);

        addQuestion(
            "What is the purpose of CFIUS?",
            "Negotiate environmental treaties",
            "Review certain foreign investments for national security risks",
            "Determine congressional election results",
            "Set international oil prices", 1);

        addQuestion(
            "What does the term rules-based international order describe?",
            "A single global government",
            "A system without international institutions",
            "International relations shaped by shared rules and institutions",
            "A mandatory worldwide military alliance", 2);

        addQuestion(
            "What is the principal objective of US freedom of navigation operations?",
            "Restrict commercial shipping",
            "Establish new territorial borders",
            "Collect international tariffs",
            "Challenge excessive maritime claims", 3);

        addQuestion(
            "What does the US Trade Representative primarily do?",
            "Develop and negotiate US trade policy",
            "Command overseas military forces",
            "Administer international criminal courts",
            "Manage domestic education policy", 0);

        addQuestion(
            "What does the US policy of extended deterrence involve?",
            "Ending military cooperation",
            "Using US deterrent capabilities to help protect allies",
            "Prohibiting all foreign military assistance",
            "Replacing alliances with trade agreements", 1);

        addQuestion(
            "What was the central purpose of the Iran nuclear agreement of 2015?",
            "Create a regional military alliance",
            "Transfer Iranian oil ownership",
            "Limit Iranian nuclear activities in exchange for sanctions relief",
            "Establish diplomatic relations with NATO", 2);

        addQuestion(
            "What is a major purpose of US diplomatic recognition?",
            "Guarantee economic assistance",
            "Grant automatic military protection",
            "Eliminate bilateral disputes",
            "Acknowledge a state or government for official relations", 3);

        addQuestion(
            "What is the purpose of a congressional authorization for use of military force?",
            "Provide legal authorization for specified military action",
            "Approve international trade tariffs",
            "Ratify environmental treaties",
            "Appoint foreign ambassadors", 0);
        //international economics and trade
        // q's 46-65
        addQuestion(
            "Why might governments restrict semiconductor exports?",
            "Reduce domestic interest rates",
            "Limit foreign access to strategic technology",
            "Eliminate domestic taxation",
            "Increase international migration", 1);

        addQuestion(
            "What does comparative advantage explain?",
            "Why all countries produce identical goods",
            "Why trade requires equal wages",
            "Why countries benefit from specializing in relatively lower-cost production",
            "Why imports always reduce national income", 2);

        addQuestion(
            "What is a potential consequence of retaliatory tariffs?",
            "Automatic currency stabilization",
            "Elimination of international competition",
            "Guaranteed increases in exports",
            "Escalation of trade disputes", 3);

        addQuestion(
            "What is a trade deficit?",
            "Imports exceeding exports",
            "Exports exceeding imports",
            "Government spending exceeding revenue",
            "Foreign investment exceeding domestic investment", 0);

        addQuestion(
            "What does most-favored-nation treatment generally require under WTO rules?",
            "Preferential treatment for military allies",
            "Nondiscriminatory treatment among trading partners subject to exceptions",
            "Identical domestic tax rates worldwide",
            "Elimination of all import restrictions", 1);

        addQuestion(
            "What is an antidumping duty intended to address?",
            "Foreign currency appreciation",
            "Domestic labor shortages",
            "Injurious imports sold below normal value",
            "International migration", 2);

        addQuestion(
            "What is a countervailing duty intended to offset?",
            "Foreign military expenditure",
            "Domestic interest rates",
            "Exchange-rate fluctuations alone",
            "Certain foreign government subsidies", 3);

        addQuestion(
            "What is a major purpose of a free trade agreement?",
            "Reduce trade barriers between participating countries",
            "Establish identical political systems",
            "Create mandatory military alliances",
            "Eliminate all domestic regulations", 0);

        addQuestion(
            "What is economic decoupling?",
            "Creating a common currency",
            "Reducing economic interdependence",
            "Increasing international migration",
            "Removing domestic taxes", 1);

        addQuestion(
            "What does friend-shoring involve?",
            "Ending international production",
            "Concentrating production in one domestic region",
            "Locating supply chains in trusted partner countries",
            "Eliminating international investment", 2);

        addQuestion(
            "What is sovereign debt?",
            "Debt owed exclusively by private households",
            "Corporate debt guaranteed by shareholders",
            "Debt owed by international charities",
            "Debt issued or owed by a national government", 3);

        addQuestion(
            "What is a currency swap agreement?",
            "An arrangement to exchange currencies under agreed terms",
            "A prohibition on foreign investment",
            "A common international tariff",
            "An agreement to eliminate national currencies", 0);

        addQuestion(
            "What is a major benefit of holding foreign exchange reserves?",
            "Eliminating all government debt",
            "Supporting external payments and currency stability",
            "Guaranteeing full employment",
            "Preventing all inflation", 1);

        addQuestion(
            "What is a non-tariff trade barrier?",
            "An ordinary income tax",
            "A reduction in import duties",
            "A quota or regulation restricting trade",
            "A foreign currency reserve", 2);

        addQuestion(
            "What is an import quota?",
            "A subsidy for foreign producers",
            "A tax on domestic wages",
            "A mandatory exchange rate",
            "A quantitative restriction on imports", 3);

        addQuestion(
            "What is the purpose of rules of origin?",
            "Determine where goods qualify as originating",
            "Determine international citizenship",
            "Establish territorial borders",
            "Regulate foreign elections", 0);

        addQuestion(
            "What is foreign direct investment?",
            "Purchasing foreign currency for tourism",
            "Investment involving a lasting interest in a foreign enterprise",
            "Receiving foreign humanitarian aid",
            "Importing consumer products", 1);

        addQuestion(
            "What is economic coercion in international relations?",
            "Voluntary cultural exchanges",
            "Ordinary diplomatic recognition",
            "Using economic pressure to influence another state's decisions",
            "Negotiating mutually beneficial trade without pressure", 2);

        addQuestion(
            "What does a balance-of-payments crisis typically involve?",
            "An increase in domestic tourism",
            "A surplus of foreign currency",
            "An increase in agricultural production",
            "Difficulty financing external payment obligations", 3);

        addQuestion(
            "What does supply chain diversification seek to reduce?",
            "Dependence on a limited number of suppliers",
            "International educational exchanges",
            "Domestic consumer choice",
            "International diplomatic representation", 0);
        // geopolitics and conflicts
        // q's 66-90
        addQuestion(
            "Why is the Strait of Hormuz strategically important?",
            "It connects the Atlantic and Pacific",
            "It is a major route for oil shipments",
            "It separates Russia and Japan",
            "It contains the Panama Canal", 1);

        addQuestion(
            "Which bodies of water does the Suez Canal connect?",
            "Atlantic and Pacific Oceans",
            "Black Sea and Caspian Sea",
            "Mediterranean Sea and Red Sea",
            "Persian Gulf and Arabian Sea", 2);

        addQuestion(
            "What makes the Taiwan Strait geopolitically significant?",
            "It separates India and Pakistan",
            "It controls access to the Black Sea",
            "It connects Europe and Africa",
            "It separates Taiwan from mainland China", 3);

        addQuestion(
            "What is a major strategic function of the Panama Canal?",
            "Connect Atlantic and Pacific shipping routes",
            "Connect the Mediterranean and Red Sea",
            "Control Persian Gulf oil exports",
            "Provide access to the Caspian Sea", 0);

        addQuestion(
            "Which countries are the members of AUKUS?",
            "Australia, Ukraine, South Korea",
            "Australia, United Kingdom, United States",
            "Austria, United Kingdom, United States",
            "Australia, United States, Japan", 1);

        addQuestion(
            "Which countries participate in the Quad?",
            "China, Russia, India, Japan",
            "United States, Canada, Mexico, Japan",
            "United States, Japan, India, Australia",
            "France, Germany, India, Australia", 2);

        addQuestion(
            "What is a major strategic concern in the South China Sea?",
            "Control of the Suez Canal",
            "European monetary integration",
            "Arctic territorial expansion",
            "Competing maritime claims and shipping access", 3);

        addQuestion(
            "What is the Korean Demilitarized Zone?",
            "A buffer zone separating North and South Korea",
            "A maritime boundary between China and Japan",
            "A military alliance between the Koreas",
            "An international trade corridor", 0);

        addQuestion(
            "Which countries primarily dispute the Kashmir region?",
            "China and Japan",
            "India and Pakistan",
            "Iran and Iraq",
            "Turkey and Greece", 1);

        addQuestion(
            "What is the strategic significance of the Bosporus?",
            "It connects the Atlantic and Pacific",
            "It connects the Persian Gulf and Arabian Sea",
            "It forms part of the maritime route between the Black Sea and Mediterranean",
            "It separates Taiwan and mainland China", 2);

        addQuestion(
            "What is a proxy conflict?",
            "A conflict exclusively involving trade",
            "A conflict without foreign involvement",
            "A conflict conducted entirely through courts",
            "A conflict involving external powers supporting opposing actors", 3);

        addQuestion(
            "What does a frozen conflict generally describe?",
            "An unresolved conflict with limited active fighting",
            "A conflict occurring exclusively in winter",
            "A formally resolved territorial dispute",
            "A temporary economic recession", 0);

        addQuestion(
            "What is an armistice?",
            "A permanent military alliance",
            "An agreement to suspend fighting",
            "A declaration of economic sanctions",
            "A transfer of territorial sovereignty", 1);

        addQuestion(
            "What does territorial sovereignty mean?",
            "A country's dependence on foreign trade",
            "A country's membership in the UN",
            "A state's authority over its territory",
            "A country's possession of nuclear weapons", 2);

        addQuestion(
            "What is a buffer state?",
            "A state without diplomatic relations",
            "A state controlling international banking",
            "A state with no territorial borders",
            "A state situated between potentially rival powers", 3);

        addQuestion(
            "What is the main purpose of China's Belt and Road Initiative?",
            "Develop infrastructure and economic connectivity",
            "Establish a universal currency",
            "Replace the United Nations",
            "Create a global nuclear alliance", 0);

        addQuestion(
            "What makes the Bab el-Mandeb Strait strategically important?",
            "It connects the Atlantic and Pacific",
            "It links the Red Sea and Gulf of Aden",
            "It separates North and South Korea",
            "It connects the Black and Caspian Seas", 1);

        addQuestion(
            "Why is the Arctic becoming more geopolitically significant?",
            "Declining interest in natural resources",
            "Its incorporation into the European Union",
            "Potential shipping routes and resource access",
            "The elimination of maritime boundaries", 2);

        addQuestion(
            "What is the primary objective of nuclear deterrence?",
            "Increase international trade",
            "Eliminate diplomatic negotiations",
            "Establish a common currency",
            "Discourage attacks through threatened retaliation", 3);

        addQuestion(
            "What is a security dilemma?",
            "One state's defensive measures increase another state's insecurity",
            "A country lacks access to international trade",
            "Two countries share identical military policies",
            "A government cannot collect sufficient taxes", 0);

        addQuestion(
            "What is a multipolar international system?",
            "A system with one dominant state",
            "A system with several major centers of power",
            "A system without sovereign states",
            "A system governed exclusively by the UN", 1);

        addQuestion(
            "What does balance-of-power theory emphasize?",
            "Universal disarmament",
            "Eliminating international competition",
            "Preventing one power from becoming overwhelmingly dominant",
            "Replacing governments with international institutions", 2);

        addQuestion(
            "What is asymmetric warfare?",
            "Conflict between equally equipped military forces",
            "Conflict conducted exclusively at sea",
            "Conflict resolved through international courts",
            "Conflict involving significantly unequal capabilities or methods", 3);

        addQuestion(
            "What is a maritime chokepoint?",
            "A narrow passage important to shipping",
            "A landlocked economic zone",
            "An international airport",
            "A domestic agricultural region", 0);

        addQuestion(
            "What does strategic autonomy generally mean?",
            "Complete economic isolation",
            "Capacity to make strategic decisions independently",
            "Mandatory membership in military alliances",
            "Elimination of foreign relations", 1);
        // diplomacy, allied organizations
        // q's 91-110
        addQuestion(
            "What is soft power?",
            "Military occupation",
            "Mandatory economic sanctions",
            "Influence through attraction and persuasion",
            "Control of another state's territory", 2);

        addQuestion(
            "What is hard power?",
            "Cultural exchanges",
            "International educational cooperation",
            "Diplomatic persuasion alone",
            "Influence through coercive military or economic capabilities", 3);

        addQuestion(
            "What is shuttle diplomacy?",
            "A mediator traveling between negotiating parties",
            "A military transportation agreement",
            "An international aviation treaty",
            "A foreign currency exchange arrangement", 0);

        addQuestion(
            "What is multilateral diplomacy?",
            "Negotiations within one domestic government",
            "Diplomatic engagement involving multiple countries",
            "A country's withdrawal from foreign relations",
            "Negotiations exclusively between two countries", 1);

        addQuestion(
            "What is bilateral diplomacy?",
            "Diplomacy involving all UN members",
            "Negotiations involving private corporations only",
            "Diplomatic engagement between two countries",
            "Diplomacy without official representatives", 2);

        addQuestion(
            "What is Track II diplomacy?",
            "Formal treaty ratification",
            "Military negotiations between governments",
            "Official ambassador appointments",
            "Unofficial dialogue among nongovernmental participants", 3);

        addQuestion(
            "What is diplomatic immunity intended to protect?",
            "Diplomats' ability to perform official functions independently",
            "All citizens traveling abroad",
            "Foreign corporations from taxation",
            "Governments from international criticism", 0);

        addQuestion(
            "What is a diplomatic demarche?",
            "A declaration of military victory",
            "A formal diplomatic communication or representation",
            "A new international currency",
            "A withdrawal from all treaties", 1);

        addQuestion(
            "What does persona non grata mean in diplomacy?",
            "A diplomat receiving special recognition",
            "A diplomat appointed to the UN",
            "A person declared unacceptable by a receiving state",
            "A person granted permanent citizenship", 2);

        addQuestion(
            "What is a confidence-building measure?",
            "An expansion of territorial claims",
            "A prohibition on negotiations",
            "A mandatory military intervention",
            "An action intended to reduce mistrust between parties", 3);

        addQuestion(
            "What is coercive diplomacy?",
            "Using threats or limited pressure to influence decisions",
            "Conducting cultural exchanges exclusively",
            "Ending all communication",
            "Establishing diplomatic immunity", 0);

        addQuestion(
            "What is mediation?",
            "Imposing a mandatory military alliance",
            "A third party facilitating negotiations",
            "Unilateral annexation",
            "A country's withdrawal from diplomacy", 1);

        addQuestion(
            "What is international arbitration?",
            "A military response to territorial disputes",
            "A system of international tariffs",
            "Dispute resolution through an agreed tribunal",
            "A diplomatic recognition ceremony", 2);

        addQuestion(
            "What is the main function of a consulate?",
            "Conduct international monetary policy",
            "Authorize military operations",
            "Administer international criminal law",
            "Provide consular services such as assistance to citizens", 3);

        addQuestion(
            "What is diplomatic reciprocity?",
            "Responding with corresponding treatment",
            "Ending diplomatic recognition",
            "Creating a universal currency",
            "Eliminating international treaties", 0);

        addQuestion(
            "What does nonalignment generally describe?",
            "Membership in every military alliance",
            "Avoidance of formal alignment with major power blocs",
            "Refusal to participate in international trade",
            "Rejection of all diplomatic communication", 1);

        addQuestion(
            "What is public diplomacy?",
            "Confidential military planning",
            "Domestic judicial administration",
            "Engagement with foreign publics to influence perceptions",
            "Negotiations exclusively between intelligence agencies", 2);

        addQuestion(
            "What is a diplomatic summit?",
            "A military training exercise",
            "A domestic legislative session",
            "A foreign currency transaction",
            "A high-level meeting between political leaders", 3);

        addQuestion(
            "What is an international coalition?",
            "A group cooperating toward a shared objective",
            "A government without foreign relations",
            "An organization regulating domestic elections",
            "A mandatory worldwide currency system", 0);

        addQuestion(
            "What is the central principle of collective security?",
            "Every country must remain neutral",
            "Participants cooperate against threats to peace",
            "All states must possess nuclear weapons",
            "Military alliances must exclude economic cooperation", 1);
        // energy and environmental intl policy
        // q's 111-130
        addQuestion(
            "What are nationally determined contributions under the Paris Agreement?",
            "Mandatory international military contributions",
            "International trade quotas",
            "National climate action commitments",
            "Foreign currency reserves", 2);

        addQuestion(
            "What does climate adaptation involve?",
            "Increasing greenhouse gas emissions",
            "Eliminating environmental monitoring",
            "Prohibiting international cooperation",
            "Adjusting to actual or expected climate impacts", 3);

        addQuestion(
            "What does climate mitigation involve?",
            "Reducing emissions or enhancing greenhouse gas sinks",
            "Increasing dependence on fossil fuels",
            "Responding only to existing flood damage",
            "Eliminating international climate negotiations", 0);

        addQuestion(
            "What is the purpose of the Montreal Protocol?",
            "Regulate nuclear weapons",
            "Phase out ozone-depleting substances",
            "Establish international oil prices",
            "Create a global carbon currency", 1);

        addQuestion(
            "What is carbon leakage?",
            "Carbon dioxide naturally leaving the atmosphere",
            "The capture of industrial carbon emissions",
            "Emissions shifting to jurisdictions with weaker climate policies",
            "The permanent elimination of fossil fuels", 2);

        addQuestion(
            "What is a carbon border adjustment intended to address?",
            "International migration",
            "Military spending disparities",
            "Foreign currency manipulation",
            "Differences in carbon costs affecting traded goods", 3);

        addQuestion(
            "What does energy security generally mean?",
            "Reliable access to affordable energy",
            "Exclusive reliance on imported oil",
            "Elimination of electricity generation",
            "Prohibition of international energy trade", 0);

        addQuestion(
            "What is OPEC primarily concerned with?",
            "International agricultural production",
            "Coordination of petroleum policies",
            "Global nuclear safeguards",
            "International carbon accounting", 1);

        addQuestion(
            "What is the purpose of the International Energy Agency?",
            "Regulate international criminal courts",
            "Administer military alliances",
            "Support energy security and energy policy cooperation",
            "Establish international territorial boundaries", 2);

        addQuestion(
            "What is a just transition?",
            "Immediate elimination of all industrial activity",
            "Expansion of fossil fuel subsidies",
            "Withdrawal from international climate agreements",
            "An energy transition addressing workers and affected communities", 3);

        addQuestion(
            "What is the purpose of the Green Climate Fund?",
            "Support climate action in developing countries",
            "Finance international military operations",
            "Regulate foreign exchange markets",
            "Subsidize global petroleum exports", 0);

        addQuestion(
            "What does climate loss and damage refer to?",
            "Routine fluctuations in energy prices",
            "Adverse climate impacts not fully avoided through mitigation or adaptation",
            "International military expenditure",
            "The cost of ordinary trade negotiations", 1);

        addQuestion(
            "What does the principle of common but differentiated responsibilities recognize?",
            "Every country has identical historical emissions",
            "Only developing countries have climate obligations",
            "Shared environmental responsibilities with differing circumstances",
            "Environmental agreements cannot involve developed countries", 2);

        addQuestion(
            "What is the primary objective of the Convention on Biological Diversity?",
            "Regulate international banking",
            "Expand petroleum production",
            "Create an international military alliance",
            "Conserve biodiversity and promote its sustainable use", 3);

        addQuestion(
            "What does CITES regulate?",
            "International trade in listed wild animals and plants",
            "International petroleum production",
            "Global currency exchange",
            "International military exports", 0);

        addQuestion(
            "What does transboundary pollution mean?",
            "Pollution contained within one factory",
            "Pollution crossing national borders",
            "Pollution caused exclusively by households",
            "Pollution eliminated through international trade", 1);

        addQuestion(
            "What is the purpose of a strategic petroleum reserve?",
            "Determine international exchange rates",
            "Eliminate renewable energy production",
            "Provide emergency oil supplies during disruptions",
            "Prohibit international petroleum trade", 2);

        addQuestion(
            "Why are critical minerals important to energy policy?",
            "They eliminate the need for electricity",
            "They determine international borders",
            "They replace all forms of energy storage",
            "They are important inputs for batteries and clean energy technologies", 3);

        addQuestion(
            "What is an emissions trading system?",
            "A market for tradable emissions allowances",
            "A mandatory international military agreement",
            "A system for exchanging foreign currencies",
            "A prohibition on environmental regulations", 0);

        addQuestion(
            "What is the primary purpose of the Basel Convention?",
            "Regulate international oil production",
            "Control transboundary movements of hazardous waste",
            "Establish international military alliances",
            "Regulate global interest rates", 1);
        // intl human rights law
        // Questions 131-150
        addQuestion(
            "What is customary international law based on?",
            "Domestic legislation from one country",
            "Decisions of private corporations",
            "General state practice accepted as law",
            "International opinion polls", 2);

        addQuestion(
            "What is the principle of non-refoulement?",
            "Mandatory deportation of all asylum seekers",
            "Automatic citizenship for all migrants",
            "Prohibition of international migration",
            "Protection against return to certain serious threats", 3);

        addQuestion(
            "What distinguishes a refugee from an internally displaced person?",
            "A refugee has crossed an international border",
            "A refugee must possess citizenship in two countries",
            "An internally displaced person must leave their country",
            "An internally displaced person cannot experience persecution", 0);

        addQuestion(
            "What is an exclusive economic zone under maritime law?",
            "A region of complete territorial sovereignty",
            "A maritime zone with specified resource rights",
            "An international free trade agreement",
            "A region without any coastal state rights", 1);

        addQuestion(
            "How far can an exclusive economic zone generally extend from coastal baselines?",
            "12 nautical miles",
            "24 nautical miles",
            "200 nautical miles",
            "500 nautical miles", 2);

        addQuestion(
            "What is the usual maximum breadth of a territorial sea under UNCLOS?",
            "100 nautical miles",
            "200 nautical miles",
            "50 nautical miles",
            "12 nautical miles", 3);

        addQuestion(
            "What does the principle of distinction require in armed conflict?",
            "Distinguishing civilians from combatants",
            "Treating every civilian as a combatant",
            "Prohibiting all humanitarian assistance",
            "Eliminating diplomatic negotiations", 0);

        addQuestion(
            "What does proportionality in international humanitarian law prohibit?",
            "All military operations",
            "Attacks expected to cause excessive incidental civilian harm relative to anticipated military advantage",
            "All military alliances",
            "Every use of economic sanctions", 1);

        addQuestion(
            "What is universal jurisdiction?",
            "Authority to regulate all foreign trade",
            "Automatic citizenship worldwide",
            "Jurisdiction over certain serious crimes regardless of where they occurred",
            "Mandatory membership in international courts", 2);

        addQuestion(
            "What does the ICC principle of complementarity mean?",
            "The ICC replaces all domestic courts",
            "The ICC prosecutes every domestic crime",
            "The ICC regulates international trade disputes",
            "The ICC generally intervenes when national proceedings are absent or not genuine", 3);

        addQuestion(
            "What is the principle of pacta sunt servanda?",
            "Treaties in force must be performed in good faith",
            "States cannot enter international agreements",
            "All treaties expire after one year",
            "Domestic laws are identical worldwide", 0);

        addQuestion(
            "What is a jus cogens norm?",
            "An optional diplomatic guideline",
            "A peremptory international legal norm permitting no derogation",
            "A temporary trade restriction",
            "A bilateral economic agreement", 1);

        addQuestion(
            "What is the central legal purpose of the Genocide Convention?",
            "Regulate maritime trade",
            "Establish international currency standards",
            "Prevent and punish genocide",
            "Create international military alliances", 2);

        addQuestion(
            "What is the purpose of the Universal Declaration of Human Rights?",
            "Regulate global tariffs",
            "Establish a common currency",
            "Determine international borders",
            "Articulate fundamental human rights and freedoms", 3);

        addQuestion(
            "What does statelessness mean?",
            "Not being considered a national by any state under its law",
            "Living outside one's country temporarily",
            "Possessing multiple nationalities",
            "Working for an international organization", 0);

        addQuestion(
            "What is an asylum seeker?",
            "A person automatically granted citizenship",
            "A person seeking international protection whose claim is not finally determined",
            "A diplomat working abroad",
            "A tourist visiting another country", 1);

        addQuestion(
            "What does the Responsibility to Protect primarily address?",
            "International currency crises",
            "Global trade disputes",
            "Protection of populations from specified atrocity crimes",
            "International agricultural subsidies", 2);

        addQuestion(
            "What is the primary function of international humanitarian law?",
            "Regulate international banking",
            "Establish international borders",
            "Determine global trade tariffs",
            "Limit the effects of armed conflict", 3);

        addQuestion(
            "What does the principle of sovereign equality establish?",
            "States possess equal juridical status",
            "All states have identical military capabilities",
            "All states have identical populations",
            "All states possess equal economic resources", 0);

        addQuestion(
            "What does the UN Charter generally prohibit in international relations?",
            "Diplomatic negotiations",
            "Threat or use of force against states, subject to recognized exceptions",
            "International economic cooperation",
            "Membership in regional organizations", 1);
    }
    // loads question numbers used in previous sessions
    public void loadUsedQuestions()
    {
        try
        {
            Scanner input =
                new Scanner(new File("usedQuestions.txt"));
            while (input.hasNextInt())
            {
                int index = input.nextInt();
                if (index >= 0 && index < questions.size())
                {
                    used.add(index);
                }
            }
            input.close();
        }
        catch (FileNotFoundException e)
        {
            System.out.println("Starting a new question history.");
        }
    }
    // saves question numbers for future sessions
    public void saveUsedQuestions()
    {
        try
        {
            PrintWriter writer =
                new PrintWriter("usedQuestions.txt");
            for (int index : used)
            {
                writer.println(index);
            }
            writer.close();
        }
        catch (FileNotFoundException e)
        {
            System.out.println("Unable to save question history.");
        }
    }
    // selects five questions without repetition within a single quiz
    public ArrayList<Question> getRandomQuestions()
    {
        ArrayList<Question> selected =
            new ArrayList<Question>();
        // Reset only when fewer than five questions remain
        if (questions.size() - used.size() < 5)
        {
            used.clear();
        }
        while (selected.size() < 5)
        {
            int index = random.nextInt(questions.size());
            if (!used.contains(index))
            {
                used.add(index);

                Question question = questions.get(index);

                question.shuffleChoices();

                selected.add(question);
            }
        }
        saveUsedQuestions();
        return selected;
    }
    public int getQuestionCount()
    {
        return questions.size();
    }
}
