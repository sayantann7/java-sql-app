import java.util.ArrayList;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        int exit = 0;
        System.out.println("Welcome to the Daily Journal Tracker");
        Scanner sc = new Scanner(System.in);
        User currentUser = null;
        Database db = new Database();
        while(exit==0)
        {
            System.out.println("0. Exit ");
            System.out.println("1. Sign in");
            System.out.println("2. Sign up");
            System.out.println("3. Sign out");
            System.out.println("4. Get user details");
            System.out.println("5. Add a journal entry");
            System.out.println("6. Fetch a journal entry");
            System.out.println("7. Delete a journal entry");
            System.out.print("Enter your choice(0,1,2,3,4,5,6,7) : ");
            int choice = Integer.parseInt(sc.nextLine());
            String userID = "";
            String name = "";
            String email = "";
            String password = "";
            String title = "";
            String content = "";
            String entryID = "";
            switch(choice)
            {
                case 0:
                    try{
                        db.con.close();
                    }catch(Exception e){
                        System.out.println(e.getMessage());
                    }
                    exit = 1;
                    break;
                case 1:
                    System.out.print("Enter your userid : ");
                    userID = sc.nextLine();
                    System.out.print("Enter your password : ");
                    password = sc.nextLine();
                    try{
                        User signedInUser = User.signIn(userID,password);
                        if(signedInUser==null){
                            System.out.println("Wrong credentials!");
                            currentUser = null;
                        }else{
                            System.out.println("Signed in!");
                            currentUser = signedInUser;
                        }
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    System.out.print("Enter your userid : ");
                    userID = sc.nextLine();
                    System.out.print("Enter your name : ");
                    name = sc.nextLine();
                    System.out.print("Enter your email : ");
                    email = sc.nextLine();
                    System.out.print("Enter your password : ");
                    password = sc.nextLine();
                    try{
                        User signedUpUser = User.signUp(userID,name,email,password);
                        currentUser = signedUpUser;
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    currentUser = null;
                    System.out.println("Signed out!");
                    break;
                case 4:
                    if(currentUser==null){
                        System.out.println("Not signed in!");
                    }else{
                        currentUser.display();
                    }
                    break;
                case 5:
                    System.out.print("Enter your title : ");
                    title = sc.nextLine();
                    System.out.print("Enter your content : ");
                    content = sc.nextLine();
                    entryID = String.valueOf(JournalEntry.noOfEntries);
                    try{
                        JournalEntry newEntry = JournalEntry.createEntry(entryID, currentUser.userID, title,content);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 6:
                    System.out.println("How do you want to fetch?");
                    System.out.println("1. Through EntryID search");
                    System.out.println("2. Through title search");
                    System.out.println("3. Through content search");
                    System.out.println("4. Through UserID search");
                    System.out.print("Enter your choice(1,2,3,4): ");
                    int fetchChoice = Integer.parseInt(sc.nextLine());

                    switch(fetchChoice){
                        case 1:
                            System.out.print("Enter the entry id to search : ");
                            String searchEntryID = sc.nextLine();
                            try{
                                JournalEntry fetchedThroughId = JournalEntry.fetchbyID(searchEntryID);
                                if(fetchedThroughId==null){
                                    System.out.println("Could not find entry");
                                }else{
                                    System.out.println("Found Entry : ");
                                    fetchedThroughId.displaySingleEntry();
                                }
                            }catch (Exception e){
                                System.out.println(e.getMessage());
                            }
                            break;
                        case 2:
                            System.out.print("Enter the title to search : ");
                            String searchTitle = sc.nextLine();
                            try{
                                JournalEntry fetchedThroughTitle = JournalEntry.fetchByTitle(searchTitle);
                                if(fetchedThroughTitle==null){
                                    System.out.println("Could not find entry");
                                }else{
                                    System.out.println("Found Entry : ");
                                    fetchedThroughTitle.displaySingleEntry();
                                }
                            }catch (Exception e){
                                System.out.println(e.getMessage());
                            }
                            break;
                        case 3:
                            System.out.print("Enter the content to search : ");
                            String searchContent = sc.nextLine();
                            try{
                                JournalEntry fetchedThroughContent = JournalEntry.fetchByContent(searchContent);
                                if(fetchedThroughContent ==null){
                                    System.out.println("Could not find entry");
                                }else{
                                    System.out.println("Found Entry : ");
                                    fetchedThroughContent.displaySingleEntry();
                                }
                            }catch (Exception e){
                                System.out.println(e.getMessage());
                            }
                            break;
                        case 4:
                            try{
                                ArrayList<JournalEntry> foundEntries = JournalEntry.fetchByUserID(currentUser.userID);
                                if(foundEntries ==null){
                                    System.out.println("Could not find entry");
                                }else{
                                    System.out.println("Found Entries : ");
                                    JournalEntry.displayMultipleEntries(foundEntries);
                                }
                            }catch (Exception e){
                                System.out.println(e.getMessage());
                            }
                            break;
                        default :
                            System.out.println("Invalid Choice!");
                            break;
                    }
                    break;
                case 7:
                    System.out.print("Enter the entry id to delete : ");
                    String deleteEntryID = sc.nextLine();
                    try{
                        JournalEntry.deletebyID(deleteEntryID);
                        System.out.println("Entry has been deleted");
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
            System.out.println();
            System.out.println();
        }
    }
}