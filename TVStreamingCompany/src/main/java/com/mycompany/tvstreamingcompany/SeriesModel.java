
package com.mycompany.tvstreamingcompany;


public class SeriesModel 
{
    public String seriesID;
    public String seriesName;
    public String seriesAge;
    public String seriesNumberOfEpisodes;

    public SeriesModel()
    {
        
        
    }
    
    

    public SeriesModel(String seriesID, String seriesName, String seriesAge, String seriesNumberOfEpisodes)
    {
        this.seriesID = seriesID;
        this.seriesName = seriesName;
        this.seriesAge = seriesAge;
        this.seriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }

    public String getSeriesID() {
        return seriesID;
    }

    public String getSeriesName()
    {
        return seriesName;
    }

    public String getSeriesAge()
    {
        return seriesAge;
    }

    public String getSeriesNumberOfEpisodes()
    {
        return seriesNumberOfEpisodes;
    }

    public void setSeriesID(String seriesID)
    {
        this.seriesID = seriesID;
    }

    public void setSeriesName(String seriesName) 
    {
        this.seriesName = seriesName;
    }

    public void setSeriesAge(String seriesAge)
    {
        this.seriesAge = seriesAge;
    }

    public void setSeriesNumberOfEpisodes(String seriesNumberOfEpisodes)
    {
        this.seriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }

    @Override
    public String toString()
    {
        return "SeriesModel{" + "seriesID=" + seriesID + ", seriesName=" + seriesName + ", seriesAge=" + seriesAge + ", seriesNumberOfEpisodes=" + seriesNumberOfEpisodes + '}';
    }
    
    
    
    
    
}
