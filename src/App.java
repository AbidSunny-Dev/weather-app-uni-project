import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.ScaleTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polyline;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

import org.json.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class App extends Application{

     Pane animationPane;

     void raindrops(){
    
                    double length = 10 + Math.random() * 10;
                    Line drop = new Line(0, 0, 3 + Math.random()*3, length);
                    drop.setStyle("-fx-stroke: rgba(173,216,230,0.7); -fx-stroke-width: 1.5;");
                    drop.setLayoutX(Math.random() * 600);
                    drop.setLayoutY(-20);

                    animationPane.getChildren().add(drop);
                    
                    TranslateTransition rainmoving = new TranslateTransition(Duration.seconds(3+Math.random()*2),drop);
                    rainmoving.setFromY(-5);
                    rainmoving.setToY(500);
                    rainmoving.setFromX(0);
                    rainmoving.setToX(Math.random()*60-30);
                    
                    rainmoving.setCycleCount(Animation.INDEFINITE);
                    rainmoving.setOnFinished(c->animationPane.getChildren().remove(drop));
                    rainmoving.play();
                
     }


    void thunder(){

        Circle c1 = new Circle(30);
        Circle c2 = new Circle(25);
        Circle c3 = new Circle(20);

        c1.setStyle("-fx-fill: #555;");
        c2.setStyle("-fx-fill: #555;");
        c3.setStyle("-fx-fill: #555;");

        // position top-right
        c1.setLayoutX(500); c1.setLayoutY(80);
        c2.setLayoutX(540); c2.setLayoutY(80);
        c3.setLayoutX(520); c3.setLayoutY(60);

        animationPane.getChildren().addAll(c1, c2, c3);

        double startX = 520; // center of cloud
        double startY = 90;  // bottom of cloud

        Polyline bolt = new Polyline(
            startX, startY,
            startX - 10, startY + 40,
            startX + 10, startY + 40,
            startX - 20, startY + 100,
            startX + 20, startY + 100,
            startX, startY + 180
        );

        bolt.setStyle("-fx-stroke: yellow; -fx-stroke-width: 3;");
        bolt.setOpacity(0);

        animationPane.getChildren().add(bolt);

        Rectangle flash = new Rectangle(600, 500);
        flash.setStyle("-fx-fill: white;");
        flash.setOpacity(0);
        animationPane.getChildren().add(flash);

        Timeline lightning = new Timeline(
    new KeyFrame(Duration.seconds(0), e -> {
        bolt.setOpacity(0);
        flash.setOpacity(0);
    }),
    new KeyFrame(Duration.seconds(1), e -> {
        bolt.setOpacity(1);
        flash.setOpacity(0.2); // subtle flash
    }),
    new KeyFrame(Duration.seconds(1.1), e -> {
        bolt.setOpacity(0);
        flash.setOpacity(0);
    })
   );

        lightning.setCycleCount(Animation.INDEFINITE);
        lightning.setDelay(Duration.seconds(Math.random() * 4));
        lightning.play();


     }


     void Snowdrops() {

                Circle snow = new Circle(3);
                snow.setStyle("-fx-fill: white;");

                snow.setLayoutX(Math.random() * 600);
                snow.setLayoutY(-10);

                animationPane.getChildren().add(snow);

                TranslateTransition snowmoving =
                    new TranslateTransition(Duration.seconds(3 + Math.random() * 2), snow);

                snowmoving.setFromY(0);
                snowmoving.setToY(600);

                // ❄️ side drift (IMPORTANT)
                snowmoving.setFromX(0);
                snowmoving.setToX(Math.random() * 50 - 25); // left/right drift

                snowmoving.setOnFinished(e -> animationPane.getChildren().remove(snow));

                snowmoving.play();
            }

    void sun(){
        Circle sun = new Circle(40);
        sun.setStyle("-fx-fill: radial-gradient(radius 100%, yellow, orange);");
        sun.setLayoutX(500);
        sun.setLayoutY(80);
        animationPane.getChildren().add(sun);

        ScaleTransition glow = new ScaleTransition(Duration.seconds(2),sun);
        glow.setFromX(1);
        glow.setToX(1.1);
        glow.setFromY(1);
        glow.setToY(1.1);
        glow.setCycleCount(Animation.INDEFINITE);
        glow.setAutoReverse(true);
        glow.play();
    }
      
    void cloud(){
        //right cloud
        Circle c1 = new Circle(30);
        Circle c2 = new Circle(25);
        Circle c3 = new Circle(20);
        c1.setStyle("-fx-fill: lightgray;");
        c2.setStyle("-fx-fill: lightgray;");
        c3.setStyle("-fx-fill: lightgray;");

        c1.setLayoutX(480); c1.setLayoutY(80);
        c2.setLayoutX(520); c2.setLayoutY(80);
        c3.setLayoutX(500); c3.setLayoutY(60);

       
        Group cloud2  = new Group(c1,c2,c3);
         animationPane.getChildren().addAll(cloud2);
        TranslateTransition rcloudmove = new TranslateTransition(Duration.seconds(6), cloud2);
        rcloudmove.setFromX(0);
        rcloudmove.setToX(-50);
        rcloudmove.setCycleCount(Animation.INDEFINITE);
        rcloudmove.setAutoReverse(true);
        rcloudmove.play();

    // ☁️ Left Cloud (3 circles)
            Circle lc1 = new Circle(28);
            Circle lc2 = new Circle(22);
            Circle lc3 = new Circle(18);

            lc1.setStyle("-fx-fill: lightgray;");
            lc2.setStyle("-fx-fill: lightgray;");
            lc3.setStyle("-fx-fill: lightgray;");

            // position (LEFT SIDE)
            lc1.setLayoutX(100); lc1.setLayoutY(100);
            lc2.setLayoutX(130); lc2.setLayoutY(100);
            lc3.setLayoutX(115); lc3.setLayoutY(80);
            Group cloud1 = new Group(lc1,lc2,lc3);
            animationPane.getChildren().add(cloud1);
            TranslateTransition lcloudmove = new TranslateTransition(Duration.seconds(6), cloud1);
        lcloudmove.setFromX(0);
        lcloudmove.setToX(50);
        lcloudmove.setCycleCount(Animation.INDEFINITE);
        lcloudmove.setAutoReverse(true);
        lcloudmove.play();

    }

    void fog(){
      
for (int i = 0; i < 5; i++) {

    Rectangle fog = new Rectangle(600, 100);
    fog.setStyle("-fx-fill: rgba(255,255,255,0.2);");

    fog.setLayoutY(i * 100);

    animationPane.getChildren().add(fog);

    TranslateTransition move = new TranslateTransition(Duration.seconds(10), fog);
    move.setFromX(-50);
    move.setToX(50);
    move.setCycleCount(Animation.INDEFINITE);
    move.setAutoReverse(true);
    move.play();
}
    }


void moon(){

    Circle moon = new Circle(40);
moon.setStyle("-fx-fill: lightyellow;");
moon.setLayoutX(500);
moon.setLayoutY(80);

// crescent effect
Circle cut = new Circle(40);
cut.setLayoutX(510);
cut.setLayoutY(70);
cut.setStyle("-fx-fill: #141e30;");

animationPane.getChildren().addAll(moon, cut);

}

//ANIMATION FUNCTION CLOSE

   


   Label title,cityLabel,tempLabel,weaLabel, otherinfoLable,suggLabel,errorCondition;
   TextField cityInput;
   HBox hourlyBox,inputRow;
   VBox dailyBox,layout,mainlayout;
   ScrollPane dailyScroll,scrollPane;
   Timeline rainspawner,snowspawner;

   StackPane root;


void getweather(String city){

       String apikey = "f18af87f5145438c392192ec5cd97645";
            String urlString = "https://api.openweathermap.org/data/2.5/forecast?q="+city+"&appid="+apikey+"&units=metric";

            try {
               URL url = new URL(urlString);
               HttpURLConnection connection = (HttpURLConnection)url.openConnection();

               BufferedReader reader;
               if(connection.getResponseCode()==200){
                   reader = new BufferedReader(
               new InputStreamReader(connection.getInputStream())
               );
               }else{
                  reader = new BufferedReader(
               new InputStreamReader(connection.getErrorStream())
               );
               }
               
               StringBuilder jsonInfo = new StringBuilder();
              String line;
               while((line=reader.readLine())!=null){
                jsonInfo.append(line);
               }
               reader.close();

               JSONObject json = new JSONObject(jsonInfo.toString());

              //INCORRECT CT NAME
                if(json.has("cod")&&(json.getInt("cod")!=200)){
                    errorCondition.setText("INVALID CITY NAME");
                    
                    title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
                    
                    if (rainspawner != null) rainspawner.stop();
                    if (snowspawner != null) snowspawner.stop();
                    animationPane.getChildren().clear();
                    animationPane.setStyle("-fx-background-color:trasparent;");
                    
                    mainlayout.getChildren().addAll(title,inputRow,errorCondition);
                    mainlayout.setAlignment(Pos.CENTER);
                    return;
                }
              //INCORRECT CT NAME CLOSE

                   JSONArray list = json.getJSONArray("list");
                   JSONObject current = list.getJSONObject(0);
                   double currentTemp = current.getJSONObject("main").getDouble("temp");               
                   double feelsLike = current.getJSONObject("main").getDouble("feels_like");
               double minTemp = current.getJSONObject("main").getDouble("temp_min");
                double maxTemp = current.getJSONObject("main").getDouble("temp_max");
                int humidity = current.getJSONObject("main").getInt("humidity");
                int weatherId = current.getJSONArray("weather").getJSONObject(0).getInt("id");
                double windspeed = current.getJSONObject("wind").getDouble("speed"); 

                  long sunset = json.getJSONObject("city").getLong("sunset");
                long sunrise = json.getJSONObject("city").getLong("sunrise");

                long utctime = current.getLong("dt");
                
                boolean isday = (utctime>sunrise && utctime<sunset);
                
               
                //BACKGROUND+SUGGESTION
               String background="";
               String weatherKeyword=""; 
               String suggestion = "";
               
                    if (weatherId >= 200 && weatherId < 300) {

                        weatherKeyword = "⚡ Thunderstorm";
                        suggestion = "Stay indoors!⛈️";
                       background = "-fx-background-color: linear-gradient(to bottom, #4e54c8, #3b4371);";
                       if(!isday){
                        background = "-fx-background-color: linear-gradient(to bottom, #141e30, #243b55);";
                       }
                       
                    }else if (weatherId >= 300 && weatherId < 400) {

                        weatherKeyword="🌧️ Light drizzle";
                        suggestion = "Maybe carry an umbrella!☔";
                        background = "-fx-background-color: linear-gradient(to bottom, #4e54c8, #8f94fb);";
                        if(!isday){
                            background = "-fx-background-color: linear-gradient(to bottom, #141e30, #243b55);";
                        }

                    }else if (weatherId >= 400 && weatherId < 600) { 

                        weatherKeyword = "🌧️ Raining ";
                        suggestion = "Don't forget your umbrella!☔";
                      background = "-fx-background-color: linear-gradient(to bottom, #4e54c8, #3b4371);";
                      if(!isday){
                        background = "-fx-background-color: linear-gradient(to bottom, #141e30, #243b55);";
                      }

                    }else if (weatherId >= 600 && weatherId < 700) {

                        weatherKeyword="❄️ Snow";
                        suggestion = "stay warm!";
                        background = "-fx-background-color: linear-gradient(to bottom, #e6dada, #274046);";

                    }else if (weatherId >= 700 && weatherId < 800) {

                        if(weatherId==741){
                            weatherKeyword = "🌫️ Fog";
                            background = "-fx-background-color: linear-gradient(to bottom, #757f9a, #d7dde8);";
                            suggestion = "Low visibility, be careful 🌫️";
                        }else{
                            weatherKeyword= "🌬️ Windy";
                            if(isday){
                               background = "-fx-background-color: linear-gradient(to bottom, #3a7bd5, #00d2ff);";
                            }else{
                                background = "-fx-background-color: linear-gradient(to bottom, #0f2027, #203a43);";
                            } 
                            suggestion = "It's Windy, hold tight 🌬️";
                        }

                    }else if (weatherId == 800) {

                    if (isday){
                        background = "-fx-background-color: linear-gradient(to bottom, #56ccf2, #f9d423);";
                        weatherKeyword= "☀️ Sunny";
                         if(currentTemp>30){
                            suggestion = "It's quite hot, stay hydrated!";
                        }else{
                        suggestion = "Enjoy your day!";
                        }
                        
                    }else{
                        weatherKeyword = "🌙Clear sky";
                        background = "-fx-background-color: linear-gradient(to bottom, #141e30, #243b55);";
                        suggestion = "Let the night sky soothe your thoughts";
                    }

                    }else if (weatherId > 800) {

                        weatherKeyword="☁️ Cloudy";
                        suggestion = "Might feel gloomy!";
                    if (isday) {
                       background = "-fx-background-color: linear-gradient(to bottom, #bdc3c7, #2c3e50);";
                     }else {
                       background = "-fx-background-color: linear-gradient(to bottom, #0f2027, #203a43);";
                        }

                    }
         layout.setStyle("-fx-background-color: transparent; -fx-padding:20;");
         animationPane.setStyle(background);
           
           //BACKGROUND+SUGGESTION CLOSE
           
           //TEXT COLOR
                String textColor="";
            if (!isday) {
                textColor = "-fx-text-fill: white;";
            }else if (weatherId >= 200 && weatherId < 600) {
                textColor = "-fx-text-fill: white;"; // rain = dark bg
            }else {
                textColor = "-fx-text-fill: black;";
            }
      
         //TEXT COLOR CLOSE

        //ANIMATION 
       
              if (rainspawner != null) rainspawner.stop();
              if (snowspawner != null) snowspawner.stop();
              animationPane.getChildren().clear();
             
              
            if(isday){
                sun();
            }else{
                moon();
            }


            if (weatherId >= 200 && weatherId < 600) {
             
             KeyFrame rainframe= new KeyFrame(Duration.millis(500),c->raindrops());
             rainspawner.getKeyFrames().add(rainframe);
            
             rainspawner.setCycleCount(Animation.INDEFINITE);
             rainspawner.play();
               
               if (weatherId >= 200 && weatherId < 300) {
                     thunder();
               }
            }else if (weatherId >= 600 && weatherId < 700) {
                
                 
                    KeyFrame snowFrame= new KeyFrame(Duration.millis(200), c-> Snowdrops());
                    snowspawner.getKeyFrames().add(snowFrame);
                
                snowspawner.setCycleCount(Animation.INDEFINITE);
                snowspawner.play();
            }else if(weatherId>800){
               
                cloud();
            }else if(weatherId==741){
                
                fog();
            }


         //ANIMATION CLOSE

          cityLabel.setText(city);
          cityLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;"+textColor);

          tempLabel.setText(currentTemp+"°C");
          tempLabel.setStyle("-fx-font-size: 30px; -fx-font-weight: bold;"+textColor);

          weaLabel.setText(weatherKeyword+"\n");
          weaLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;"+textColor);

          otherinfoLable.setText(
            maxTemp+"°/"+minTemp+" Feels like "+feelsLike + "°C\n"
            +"Wind "+windspeed+"m/s\n"+
            "Humidity "+humidity 
          );
          otherinfoLable.setStyle(textColor+"-fx-font-size: 15px;-fx-font-weight: bold;");

          suggLabel.setText(suggestion);
          suggLabel.setStyle(textColor+"-fx-font-size: 15px;");  
         
           title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;"+textColor);
             errorCondition.setText(""); 



             //HOUR FORCASTING 


      hourlyBox.getChildren().clear();
      for(int i=0;i<8;i++){
        JSONObject object = list.getJSONObject(i);
        long dt = object.getLong("dt");
        double temp = object.getJSONObject("main").getDouble("temp");
        int id = object.getJSONArray("weather").getJSONObject(0).getInt("id");
        long timezoneofset = json.getJSONObject("city").getLong("timezone");
        
         LocalTime time = Instant.ofEpochSecond(dt+timezoneofset)
        .atZone(ZoneId.of("UTC"))
        .toLocalTime();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("h a");
        String hourText = time.format(formatter);
        String icon = "";
        if (id >= 200 && id < 300) icon = "⛈️";
        else if (id >= 300 && id < 600) icon = "🌧️";
        else if (id == 800){
            if(dt>sunrise&&dt<sunset){
                icon = "☀️";
            }else{
                icon = "🌙";
            }
        }
        else if (id > 800) icon = "☁️";
        else if (id >= 600) icon = "❄️";

        Label timeLabel = new Label(hourText);
        timeLabel.setStyle(textColor+"-fx-font-weight:bold;");

    Label iconLabel = new Label(icon);
    iconLabel.setStyle(textColor+"-fx-font-weight:bold;");

    Label templLabel = new Label((int)temp + "°");
    templLabel.setStyle(textColor+"-fx-font-weight:bold;");

    VBox card = new VBox(5, timeLabel, iconLabel, templLabel);
    card.setAlignment(Pos.CENTER);
    card.setPrefWidth(70);

    card.setStyle(
        background +
        "-fx-background-radius: 15;" +
        "-fx-padding: 10;"
    );


    hourlyBox.getChildren().add(card);
      }

             // HOUR FORCASTING CLOSE

            

           //DAYS FORCASTING 
           dailyBox.getChildren().clear();

          for(int i=0;i<list.length();i+=8){

            JSONObject dayObject = list.getJSONObject(i);
            double mindayTemp = Double.MAX_VALUE;
            double maxdayTemp = Double.MIN_NORMAL;
            long dt = dayObject.getLong("dt");
            long timezoneofcity = json.getJSONObject("city").getLong("timezone");

            for (int j = i; j < (i + 8) && j < list.length(); j++) {

                JSONObject obj = list.getJSONObject(j);
                double temp = obj.getJSONObject("main").getDouble("temp");

                if (temp < mindayTemp) mindayTemp = temp;
                if (temp > maxdayTemp) maxdayTemp = temp;
            }

            DayOfWeek day =
                Instant.ofEpochSecond(dt+timezoneofcity)
                .atZone(ZoneId.of("UTC"))
                .getDayOfWeek();
              String dayname = day.toString();

             JSONObject weather = dayObject.getJSONArray("weather").getJSONObject(0);
                int id = weather.getInt("id");

                String icon = "";

                if (id >= 200 && id < 300) icon = "⛈";
                else if (id >= 500 && id < 600) icon = "🌧";
                else if (id == 800) icon = "☀️";
                else if (id > 800) icon = "☁️";
                else if (id >= 600) icon = "❄️";

                Label dayLabel = new Label(dayname);
                dayLabel.setStyle(textColor+"-fx-font-weight:bold;");

                Label iconLabel = new Label(icon);
                iconLabel.setStyle(textColor+"-fx-font-weight:bold;");

                Label daytempLabel = new Label((int)maxdayTemp + "° / " + (int)mindayTemp + "°");
                daytempLabel.setStyle(textColor+"-fx-font-weight:bold;");

                HBox dayRow = new HBox(10, dayLabel, iconLabel, daytempLabel);
                dayRow.setAlignment(Pos.CENTER);
                dayRow.setMinWidth(600);
                dayRow.setStyle(
                  background+
                  "-fx-background-radius: 10;" +
                  "-fx-padding: 10;"
                ); 
             dailyBox.getChildren().add(dayRow);

          }




           //DAYS FORCASTING CLOSE


           layout.setSpacing(15);
           layout.getChildren().addAll(title,inputRow,cityLabel,tempLabel,weaLabel,otherinfoLable,suggLabel);
           layout.setAlignment(Pos.CENTER);

           mainlayout.getChildren().addAll(layout,scrollPane,dailyScroll);
           mainlayout.setAlignment(Pos.CENTER);


            

            } catch (Exception exception) {
             
                  title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

                errorCondition.setText("ERROR!");

                    hourlyBox.getChildren().clear();
                    dailyBox.getChildren().clear();
                    
                    animationPane.getChildren().clear();
                    animationPane.setStyle("-fx-background-color:trasparent;");

                    mainlayout.getChildren().addAll(title,inputRow,errorCondition);
                    mainlayout.setAlignment(Pos.CENTER);


            }


}



  


    @Override
    public void start(Stage stage){
            title = new Label("🌦 WEATHER APP");
           

            cityLabel = new Label();
            tempLabel = new Label();
            weaLabel = new Label();
           otherinfoLable = new Label();
           suggLabel = new Label();


            cityInput = new TextField();
           cityInput.setPromptText("Enter City Name");
           cityInput.setPrefWidth(150);
           cityInput.setMaxWidth(Double.MAX_VALUE);

           Button button = new Button("Get Weather");
           button.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");

            errorCondition = new Label();
           errorCondition.setStyle("-fx-font-size: 14px;");

             inputRow = new HBox(10,cityInput,button);
           inputRow.setAlignment(Pos.CENTER);

            layout = new VBox();
           

             mainlayout = new VBox(15);
          

            animationPane = new Pane();
            root = new StackPane(animationPane,mainlayout);


             rainspawner=new Timeline();
             snowspawner=new Timeline();


               
             hourlyBox = new HBox(15);
            hourlyBox.setAlignment(Pos.CENTER_LEFT);

             scrollPane = new ScrollPane(hourlyBox);
            scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
            scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
            scrollPane.setFitToHeight(true);
            scrollPane.setPrefHeight(120);


          dailyBox = new VBox(10);
         dailyBox.setAlignment(Pos.CENTER);

         dailyScroll = new ScrollPane(dailyBox);

        dailyScroll.setFitToWidth(true);
        dailyScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        dailyScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        dailyScroll.setPrefHeight(200);


    //default weather
     getweather("sylhet");


           //pressing button
           button.setOnAction(e->{
            layout.getChildren().clear();
            mainlayout.getChildren().clear();
            String city = cityInput.getText();
             getweather(city);
           });

        
        Scene scene = new Scene(root,600,800);
        

        stage.setTitle("WEATHER APP");
        stage.setScene(scene);
        stage.show();
      
    }
    public static void main(String[] args) {
        launch(args);
    }
}
