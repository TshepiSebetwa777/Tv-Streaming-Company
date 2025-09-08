

import com.mycompany.tvstreamingcompany.Series;

import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;



/**
 *
 * @author Sebetwa
 */
public class UnitTests
{
    ArrayList<Series> models;
    Series seriesApp;
   

    @org.junit.jupiter.api.BeforeEach
    public void setUp() throws Exception 
    {
        ArrayList<Series> models = new ArrayList<>();
        Series seriesApp = new Series();
        
        models.add(new Series("t123", "Dawn of the dead", "18", "10"));
        models.add(new Series("t456", "Clutter", "12", "2"));
    }
    
    @Test
    public void TestSearchSeries()
    {
        Series result = seriesApp. searchSeries(models, "t123");
        assertNotNull(result,"should be found");
        
        assertEquals("Clutter",result.getSeriesName());
    
    }
    
    
}


