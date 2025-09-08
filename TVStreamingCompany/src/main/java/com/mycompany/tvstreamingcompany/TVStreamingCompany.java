

package com.mycompany.tvstreamingcompany;


import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;


public class TVStreamingCompany {

    public static void main(String[] args) 
            
    {
        ArrayList<Series> models = new ArrayList<>();
        models.add(new Series("t123", "Dawn of the dead", "18", "10"));
        models.add(new Series("t456", "Clutter", "12", "2"));
        models.add(new Series("t265", "Fast and Furious", "6","7"));
        for (;;) 
        {
             int value = 0;
        int menuOption = 0;
           
            Scanner scan = new Scanner(System.in);
            System.out.println(" LATEST SERIES - 2025 \n"
                              + "**********************\n"
                              + "Enter (1) t lauch menu or any other key to exit");



            try
            {
                  value = scan.nextInt();
            }
            catch (InputMismatchException numberMismatch)
            {
                System.out.println("The valuse you entered is not a number,please enter a number");
            }





            if (value != 1)
            {
                System.exit(0); 
            }
            else 
            {
                System.out.println("Please select one of the menu items");
                System.out.println("(1) Capture a new series");
                System.out.println("(2)Search for a series");
                System.out.println("(3)Update series age restriction");
                System.out.println("(4)Deleete a seroes");
                System.out.println("(5)Print series report - 2025");
                System.out.println("(6)Exit application");

                 try
            {
                  menuOption = scan.nextInt();
            }
            catch (InputMismatchException numberMismatch)
            {
                System.out.println("The valuse you entered is not a number,please enter a number");
            }
                if (menuOption == 1)
                {
                    System.out.println("CAPTURE NEW SERIES");
                    System.out.println("**********************");
                    System.out.println("ENTER SERIES ID");
                    scan.nextLine();
                    String seriesId = scan.nextLine();
                    System.out.println("ENTER THE SERIES NAME");
                    String seriesName = scan.nextLine();
                    System.out.println("ENTER SERIES AGE RESTRICTION");
                    String ageRes = scan.nextLine();
                   
                    

                    int ageRestriction = 0;


                    try {
                          ageRestriction = Integer.parseInt(ageRes);
                        }
                    catch (NumberFormatException e) 

                        {
                            System.out.println("Value entered for age is invalid");

                        }
                    Series searchSeries = new Series();
                    boolean isValid =   searchSeries.isAgeResValid(ageRestriction);
                    
                    while (isValid == false )
                    {
                        System.out.println("You have entered an incorect series age"
                                          + "please re-enter the series age");
                        ageRes = scan.nextLine();

                        try 
                        {

                           ageRestriction = Integer.parseInt(ageRes);
                        } catch (NumberFormatException e) 
                        {
                            System.out.println("Value entered for age is invalid");
                        }
                        
                        isValid =   searchSeries.isAgeResValid(ageRestriction);
                    }
                    System.out.println("ENTER SERIES NUMBER OF EPISODES");
                    String numEpisodes = scan.nextLine();
                    
                    searchSeries = new Series(seriesId, seriesName, ageRes, numEpisodes);

                    searchSeries.captureSeries(models, searchSeries);
                    System.out.println("Series successfully captured");

                }
                else if (menuOption == 2)
                {

                   

                    System.out.println("Enter series ID to search");
                    scan.nextLine();
                    String seriesId = scan.nextLine();

                    Series SearchSeries = new Series();

                    SearchSeries = SearchSeries.searchSeries(models, seriesId);


                    System.out.println(SearchSeries.toString());
                    if (SearchSeries.getSeriesID().equalsIgnoreCase(seriesId))
                    {
                        System.out.println("Series ID"+ SearchSeries.getSeriesID());
                        System.out.println("Search Name"+ SearchSeries.getSeriesName());
                        System.out.println("Series Age restriction "+SearchSeries.getSeriesAge());
                        System.out.println("Series Number of episodes"+SearchSeries.getSeriesNumberOfEpisodes());

                    }
                    else
                    {
                        System.out.println("Series with ID:"+ seriesId + "was not found");
                    }
                }
                else if (menuOption == 3)
                {
                    
                    String seriesId = null;

                    System.out.println("Enter the series ID to update");
                    scan.nextLine();
                    seriesId = scan.nextLine();

                    Series searchSeries = new Series();


                    searchSeries = searchSeries.searchSeries(models, seriesId);

                    System.out.println("Enter the series name");
                    String seriesName = scan.nextLine();
                    System.out.println("Enter series Age restriction");
                    String seriesAge = scan.nextLine();
                    System.out.println("Enter series number of episodes");
                    String seriesNumberOfEpisodes = scan.nextLine();


                    System.out.println(searchSeries.toString());

                    searchSeries.updateSeries(searchSeries, seriesName, seriesAge, seriesNumberOfEpisodes);

                    System.out.println(searchSeries.toString());

                }
                else if (menuOption == 4)
                {
                    Series  searchSeries = new Series();
                    System.out.println(" Enter series ID to delete:");
                    scan.nextLine();
                    String seriesId = scan.nextLine();

                    searchSeries = searchSeries.searchSeries(models, seriesId);

                    System.out.println("Are you sure you want to delete the series");
                    System.out.println("Enter Y if yes");
                    String Answer = scan.nextLine();

                    searchSeries.deleteSeires(models, Answer, searchSeries);
                }

                else if (menuOption == 5)
                {
                   Series searchSeries = new Series();
                   searchSeries.seriesReport(models);
                }

                else if (menuOption == 6)
                {
                    Series searchSeries = new Series();
                    searchSeries.exitSeriesApplication();
                }
            } 
        }
    }
}