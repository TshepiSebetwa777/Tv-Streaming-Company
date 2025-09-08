
package com.mycompany.tvstreamingcompany;

import java.util.ArrayList;

public class Series extends SeriesModel
{

    public Series() 
    {
    }

    public Series(String seriesID, String seriesName, String seriesAge, String seriesNumberOfEpisodes) 
    {
        super(seriesID, seriesName, seriesAge, seriesNumberOfEpisodes);
    }
    

    public void captureSeries( ArrayList<Series> models, Series SearchSeries )
    {
       models.add(SearchSeries);
        System.out.println("Series captured successfully");
      

    }
    
    public boolean isAgeResValid(int ageRestriction)
    {
        boolean isValid = true;
        
        if ((ageRestriction < 2) || (ageRestriction >18))
        {
            isValid = false;
        
        }
        
       return isValid;
    
    }
            
            
    public Series searchSeries(ArrayList<Series> models, String seriesID )
    {
        Series searchSeries = new Series();
         for (int i = 0; i < models.size();i++)
                    
                {
                    SeriesModel currentSeries = models.get(i);
                    if (currentSeries.getSeriesID().equalsIgnoreCase(seriesID))
                    {
                      searchSeries.setSeriesID(currentSeries.getSeriesID());
                      searchSeries.setSeriesName(currentSeries.getSeriesName());
                      searchSeries.setSeriesAge(currentSeries.getSeriesAge());
                      searchSeries.setSeriesNumberOfEpisodes(currentSeries.getSeriesNumberOfEpisodes());
                    }
                
                }
         return searchSeries;
    
    }
    public void updateSeries(Series searchSeries, String seriesName, String seriesAge,String seriesNumberOfEpisodes )
    {
         
                    searchSeries.setSeriesName(seriesName);
                    searchSeries.setSeriesAge(seriesAge);
                    searchSeries.setSeriesNumberOfEpisodes(seriesNumberOfEpisodes);
                    
    
    }
    public void deleteSeires(ArrayList<Series> models, String Answer, Series searchSeries)
    {
          if (Answer.equalsIgnoreCase("Y"))
                    {
                      models.remove(searchSeries);
                      System.out.println("-----------------------------");
                      System.out.println("The"+searchSeries+"was deleted successfully");
                      System.out.println("-----------------------------");
                    }
          
        
    
    }
    public void seriesReport(ArrayList<Series> models)
    {
         for (int i = 0; i < models.size();i++)
                 {
                     System.out.println("Series "+ (i + 1));
                     System.out.println("-----------------------------");
                     System.out.println("Series ID"+ models.get(i).getSeriesID());
                     System.out.println("Series Name"+ models.get(i).getSeriesName());
                     System.out.println("Series Age Restriction" + models.get(i).getSeriesAge());
                     System.out.println("Nummber of episodes "+  models.get(i).getSeriesNumberOfEpisodes());
                     System.out.println("-----------------------------");
                     
                 }
    }
    public void exitSeriesApplication()
    {
        System.out.println("You have exited successfully");
         System.exit(0);
    
    }
   
   
    
    
  
}
