package com.futurepath.config;

import com.futurepath.model.ContentItem;
import com.futurepath.repository.ContentItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class MindLiftMessageSeeder implements CommandLineRunner {
    private final ContentItemRepository repository;

    public MindLiftMessageSeeder(ContentItemRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        List<String> existingKeys = new ArrayList<>();
        for (ContentItem item : repository.findByCategoryIgnoreCase("MINDLIFT")) {
            existingKeys.add(key(item.getSubcategory(), item.getTitle()));
        }
        int added = 0;

        // 100 messages: Feeling Drained
        added += seedCategory("Feeling Drained", "Rest is part of progress.",
                new String[]{
                    "Today, you are allowed to take things gently.",
                    "You do not have to earn the right to rest.",
                    "A slower day can still be a meaningful day.",
                    "You are more than the tasks on your list.",
                    "Even small efforts deserve recognition.",
                    "You can pause without giving up on your goals.",
                    "Your pace is allowed to change from day to day.",
                    "Taking care of yourself is worthwhile work.",
                    "You do not need to solve everything at once.",
                    "Let this moment be a chance to reset."
                },
                new String[]{
                    "Choose one manageable next step, then give yourself room to breathe.",
                    "Let enough be enough for today; you can continue when you are ready.",
                    "Your needs matter, even when other things feel urgent.",
                    "Rest can help you return with a clearer mind.",
                    "Be as patient with yourself as you would be with someone you care about.",
                    "Small progress counts, and so does taking a break.",
                    "You are allowed to make a little space for quiet.",
                    "Tomorrow does not require you to have everything figured out.",
                    "Give yourself credit for what you have carried so far.",
                    "Move forward gently, without turning today into a race."
                }, existingKeys);

        // 100 messages: Feeling Overwhelmed
        added += seedCategory("Feeling Overwhelmed", "When everything feels like too much, begin with one thing.",
                new String[]{
                    "When everything feels urgent, pause and choose what truly needs attention first.",
                    "You do not have to hold every responsibility in your mind at the same time.",
                    "A long list is made of individual tasks, not one impossible task.",
                    "It is okay to ask someone you trust to help you think things through.",
                    "You can set a boundary around what you are able to do today.",
                    "Take a moment to notice what is within your control right now.",
                    "Feeling overwhelmed does not mean you are incapable.",
                    "You are allowed to break a big task into smaller pieces.",
                    "Give yourself permission to step away and regroup.",
                    "One clear next step can be enough for this moment."
                },
                new String[]{
                    "Write down the next action and leave the rest for later.",
                    "Start with the smallest useful step instead of the whole mountain.",
                    "You do not need to answer every demand immediately.",
                    "Take a breath, get some water, and return to one priority.",
                    "Progress becomes easier to see when you separate tasks into parts.",
                    "Support is a resource, not a sign of weakness.",
                    "Make room for what matters most and let the less urgent wait.",
                    "You can revisit the plan after you have had a moment to reset.",
                    "Focus on the next few minutes rather than the entire week.",
                    "Being thoughtful about your limits is a responsible choice."
                }, existingKeys);

        // 100 messages: Losing Motivation
        added += seedCategory("Losing Motivation", "For days when your motivation feels far away.",
                new String[]{
                    "Motivation does not have to arrive before you begin.",
                    "Some days, showing up in a small way is enough.",
                    "You can make progress without feeling inspired every minute.",
                    "Remember why this goal mattered to you when you first chose it.",
                    "Your next step can be smaller than you originally planned.",
                    "A pause does not erase the effort you have already made.",
                    "You are allowed to adjust your approach when something is not working.",
                    "Do not confuse a difficult moment with a permanent lack of ability.",
                    "Starting again is a skill you can practice.",
                    "Your goals are built through ordinary actions as well as big moments."
                },
                new String[]{
                    "Set a timer for a short focus session and begin with one task.",
                    "Make the first step easy enough that you can do it today.",
                    "Notice what helps you feel curious, capable, or interested again.",
                    "Celebrate the action you take, not only the final result.",
                    "Ask for encouragement or company if getting started feels difficult.",
                    "Return to your goal with patience rather than pressure.",
                    "Let a little progress rebuild your confidence.",
                    "Try a different method instead of judging yourself for struggling.",
                    "Keep your reason close, and let your pace be realistic.",
                    "You can begin with five minutes; the beginning matters."
                }, existingKeys);

        // 100 messages: Academic Pressure
        added += seedCategory("Academic Pressure", "Encouragement for assignments, exams, deadlines, and learning.",
                new String[]{
                    "An exam measures a portion of what you know, not your whole potential.",
                    "You do not need to understand an entire lesson in one sitting.",
                    "One difficult subject does not cancel out your strengths.",
                    "Your effort is meaningful even when the result takes time to show.",
                    "Deadlines can feel heavy, so turn them into smaller checkpoints.",
                    "Ask questions when a topic is unclear; that is part of learning.",
                    "A mistake can show you what to practice next.",
                    "You are allowed to take breaks while preparing for something important.",
                    "Comparing grades rarely tells the full story of someone's learning.",
                    "Your education is a journey, not a competition against everyone else."
                },
                new String[]{
                    "Choose one topic to review, then take a short, planned break.",
                    "Start with the question you understand and build from there.",
                    "Make a realistic plan that includes sleep, meals, and rest.",
                    "Reach out to a teacher or classmate when you need clarification.",
                    "Focus on what you can prepare today rather than every possible outcome.",
                    "Your worth stays the same whether a score is high or low.",
                    "Use feedback as information, not as a label about who you are.",
                    "Take the next assignment one section at a time.",
                    "Learning is allowed to be challenging; that does not mean you cannot learn it.",
                    "Give your best effort while treating yourself with fairness."
                }, existingKeys);

        // 100 messages: Uncertain About the Future
        added += seedCategory("Uncertain About the Future", "For students who are still discovering what comes next.",
                new String[]{
                    "You do not need to decide your entire future today.",
                    "Uncertainty can be a sign that you are still exploring possibilities.",
                    "Changing your mind after learning something new is allowed.",
                    "There is more than one meaningful path toward a fulfilling life.",
                    "You can take your next step without seeing the whole road.",
                    "Your interests may grow as you meet new people and try new things.",
                    "Not knowing yet does not mean you are behind.",
                    "You are allowed to ask questions before making a big decision.",
                    "A course or career choice is important, but it does not define all of you.",
                    "Your future can be shaped by small discoveries made along the way."
                },
                new String[]{
                    "Gather information, talk to someone experienced, and give yourself time.",
                    "Explore one option instead of trying to compare every possibility at once.",
                    "Notice what interests you, what matters to you, and what you want to learn.",
                    "Let curiosity guide your next question.",
                    "You can make an informed choice without needing a perfect guarantee.",
                    "Ask for guidance while keeping your own values in the conversation.",
                    "Every experience can teach you something useful about your direction.",
                    "Your path does not have to look like someone else's to be worthwhile.",
                    "Make the next decision, then allow yourself to learn from it.",
                    "There is room for growth and change in the years ahead."
                }, existingKeys);

        // 100 messages: Words of Encouragement
        added += seedCategory("Words of Encouragement", "Positive reminders for confidence, patience, and everyday growth.",
                new String[]{
                    "You bring something valuable to every room you enter.",
                    "You are learning more than you realize through each experience.",
                    "Your voice and ideas deserve to be heard.",
                    "You can be proud of progress that nobody else noticed.",
                    "Your kindness is a strength worth protecting.",
                    "You are allowed to be a beginner and still believe in your potential.",
                    "The effort you make today can support the opportunities of tomorrow.",
                    "You can learn from feedback without letting it define you.",
                    "There are strengths in you that are still unfolding.",
                    "You deserve the same patience and encouragement you offer others."
                },
                new String[]{
                    "Keep making choices that reflect the person you want to become.",
                    "Give yourself credit for trying, learning, and beginning again.",
                    "Let your next step be guided by hope and practical action.",
                    "Stay open to learning something new about yourself.",
                    "Celebrate the progress you can make, even when it is quiet.",
                    "Carry your confidence with humility and your goals with patience.",
                    "Choose encouragement over harsh self-judgment today.",
                    "Let your actions be steady, even when the results take time.",
                    "Remember that growth is not always easy to see while it is happening.",
                    "Keep going at a pace that allows you to care for yourself too."
                }, existingKeys);

        // 100 Bible verse reflections using public-domain KJV excerpts
        added += seedBibleVerses(existingKeys);
        System.out.println("MindLift seeder: " + added + " new messages added; existing messages left unchanged.");
    }

    private int seedCategory(String category, String description, String[] openings, String[] closings, List<String> existingKeys) {
        int added = 0;
        for (int i = 0; i < openings.length; i++) {
            for (int j = 0; j < closings.length; j++) {
                int number = i * closings.length + j + 1;
                String title = String.format("%s — Reminder %03d", category, number);
                String k = key(category, title);
                if (existingKeys.contains(k)) continue;
                ContentItem item = new ContentItem();
                item.setCategory("MINDLIFT");
                item.setSubcategory(category);
                item.setTitle(title);
                item.setDescription(description);
                item.setContent(openings[i] + " " + closings[j]);
                item.setStatus("PUBLISHED");
                repository.save(item);
                existingKeys.add(k);
                added++;
            }
        }
        return added;
    }

    private int seedBibleVerses(List<String> existingKeys) {
        String[][] verses = new String[][]{
            {"Proverbs 3:5", "Trust in the LORD with all thine heart; and lean not unto thine own understanding."},
            {"Isaiah 41:10", "Fear thou not; for I am with thee: be not dismayed; for I am thy God."},
            {"Philippians 4:6", "Be careful for nothing; but in every thing by prayer and supplication with thanksgiving let your requests be made known unto God."},
            {"Psalm 46:1", "God is our refuge and strength, a very present help in trouble."},
            {"Matthew 11:28", "Come unto me, all ye that labour and are heavy laden, and I will give you rest."},
            {"Joshua 1:9", "Be strong and of a good courage; be not afraid, neither be thou dismayed."},
            {"Psalm 23:1", "The LORD is my shepherd; I shall not want."},
            {"Romans 12:12", "Rejoicing in hope; patient in tribulation; continuing instant in prayer."},
            {"2 Corinthians 12:9", "My grace is sufficient for thee: for my strength is made perfect in weakness."},
            {"Psalm 37:5", "Commit thy way unto the LORD; trust also in him; and he shall bring it to pass."}
        };
        String[] reflections = new String[]{
            "Let this passage remind you that you do not have to carry every question alone.",
            "Take a quiet moment to reflect on the comfort and guidance in these words.",
            "When the next step feels unclear, return to this promise and move with patience.",
            "Let faith make room for courage, even while you are still learning what to do.",
            "These words can be a gentle reminder to seek peace and wise support.",
            "Carry this verse with you as encouragement through today's responsibilities.",
            "Pause, reflect, and let this message bring your attention back to hope.",
            "Use this reminder as an invitation to pray, reflect, and ask for guidance.",
            "Let the meaning of this passage encourage you to meet today with steadiness.",
            "Return to this verse whenever you need a moment of spiritual reassurance."
        };
        int added = 0;
        for (int i = 0; i < verses.length; i++) {
            for (int j = 0; j < reflections.length; j++) {
                int number = i * reflections.length + j + 1;
                String title = String.format("Bible Verses — Reflection %03d", number);
                String k = key("Bible Verses", title);
                if (existingKeys.contains(k)) continue;
                ContentItem item = new ContentItem();
                item.setCategory("MINDLIFT");
                item.setSubcategory("Bible Verses");
                item.setTitle(title);
                item.setDescription("A Bible passage and reflection for your journey. " + verses[i][0]);
                item.setContent("\"" + verses[i][1] + "\" (" + verses[i][0] + ")\n\n" + reflections[j]);
                item.setStatus("PUBLISHED");
                repository.save(item);
                existingKeys.add(k);
                added++;
            }
        }
        return added;
    }

    private String key(String category, String title) {
        String c = category == null ? "" : category.trim().toLowerCase();
        String t = title == null ? "" : title.trim().toLowerCase();
        return c + "::" + t;
    }
}