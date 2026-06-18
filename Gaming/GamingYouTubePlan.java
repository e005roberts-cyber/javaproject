// Gaming/YouTube Improvement Plan Program
// Name: Emmanuel Adedotun Roberts
// Matric Number: EU240102-4243

import java.util.Scanner;
public class GamingYouTubePlan {
    public static void main(String[]args){
        Scanner input = new
    Scanner(System.in);

    //Variables
    String channelName;
    String genre;
    int uploadPerWeek;
    int practiceHours;
    int targetSubscribers;

    //Input Section
    System.out.println("===== GAMING/YOUTUBE IMPROVEMENT PLAN =====");
    System.out.println("Enter Your Channel Name: ");
    channelName = input.nextLine();

    System.out.print("Enter Your Main Genre: ");
    genre = input.nextLine();

    System.out.print("How Many Videos Will You Upload Per Week?: ");
    uploadPerWeek = input.nextInt();

    System.out.print("How Many Hours Will You Practice Daily?: ");
    practiceHours = input.nextInt();

    System.out.print("Enter Your Target Subscribers:");
    targetSubscribers = input.nextInt();

    //Output Section
    System.out.println("======== YOUR IMPROVEMENT PLAN =====");
    System.out.println("Channel Name: " + channelName);
    System.out.println("Main Genre: " + genre);
    System.out.println("Weekly Upload Goal: " + uploadPerWeek + "videos");
    System.out.println("Daily Practice Time: " + practiceHours + "hours");
    System.out.println("Subscriber Goal: " + targetSubscribers);

    //Success Tips
    System.out.println("===== SUCCESS TIPS =====");
    System.out.println("1. Upload vieos consistently or whenever you're free.");
    System.out.println("2. Improve editing and thumbnails without AI or take animation classes.");
    System.out.println("3. Practice gaming skills/whatever necessary skill with your genre daily.");
    System.out.println("4. Interact with your audience through comment sections and make polls to ask what else they'd love to see.");
    System.out.println("5. Follow gaming trends or the latest and most popular of youtubers and try to complete challenges.");
    
    input.close();
    }

}