package com.example.wine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WineApplication {

	public static void main(String[] args) {
		SpringApplication.run(WineApplication.class, args);

		public static void main(String[] args) throws IOException{
		SpringApplication.run(WineApplication.class, args);

		URL url = 
    new URL("https://catalogue.data.gov.bc.ca/dataset/e43be180-7511-4e6f-84d3-ad6c9f5c3e2b/resource/09a4eba7-c357-4764-8ef8-5f0499e11a3e/download/bc_liquor_store_product_price_list_february_2026.csv");
    URLConnection connection = url.openConnection();

        InputStreamReader input = new InputStreamReader(connection.getInputStream());
        BufferedReader buffer = null;
        String line = "";
        String csvSplitBy = ",";

    try {

            buffer = new BufferedReader(input);
            
            while ((line = buffer.readLine()) != null) {
                String[] item = line.split(csvSplitBy);
                ArrayList<Wine> wines = new ArrayList<>();


                if (item[0].equals("Wine")){

                    Wine w = new Wine();

                    System.out.println(line);

                }
                
                //System.out.println("room [capacity =" + room[0] + " , price=" + room[1]);
            }

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (buffer != null) {
                try {
                    buffer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

    }
	}

}
