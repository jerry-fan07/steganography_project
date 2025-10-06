import java.util.*;

public class InvertColors {

    public static void main(String[] args){
        Picture seagull = new Picture("seagull.jpg");
        Picture invertedSeagull = invertColors(seagull);
        Picture invertedSeagull2 = invertColors(seagull, 4, 4, 8);
        seagull.explore();
        invertedSeagull.explore();
        invertedSeagull2.explore();

    }
    
    public static Picture invertColors(Picture pic){

        Picture inverted = new Picture(pic);
        Pixel[][] picArray = inverted.getPixels2D();

        for (int i = 0; i < inverted.getHeight(); i++){
            for (int j = 0; j < inverted.getWidth(); j++){
                picArray[i][j].setRed(255 - picArray[i][j].getRed());
                picArray[i][j].setGreen(255 - picArray[i][j].getGreen());
                picArray[i][j].setBlue(255 - picArray[i][j].getBlue());
            }
        }
        return inverted;
    }

    public static Picture invertColors(Picture pic, int redScale, int greenScale, int blueScale){
        Picture inverted = new Picture(pic);
        Pixel[][] picArray = inverted.getPixels2D();

        if(redScale>10 || redScale<0 || greenScale>10 || greenScale<0 || blueScale>10 || blueScale<0){
            System.out.println("PLEASE ENTER VALUES BETWEEN 0-10 FOR COLOR SCALE");
            return null;
        }

        for (int i = 0; i < inverted.getHeight(); i++){
            for (int j = 0; j < inverted.getWidth(); j++){
                picArray[i][j].setRed(255 -(picArray[i][j].getRed()*(10-redScale)/10));
                picArray[i][j].setGreen(255 - (picArray[i][j].getGreen()*(10-greenScale)/10));
                picArray[i][j].setBlue(255 - (picArray[i][j].getBlue()*(10-blueScale)/10));
            }
        }
        return inverted;
    }
    
        
    /*public static Picture invertColors(Picture pic){

        Picture inverted = new Picture(pic);
        Pixel[][] picArray = inverted.getPixels2D();
        ArrayList<ArrayList<Pixel>> pixArrayList = new ArrayList<ArrayList<Pixel>>();

        for (Pixel[] pixel: picArray){
            ArrayList<Pixel> pixelsList = new ArrayList<Pixel>();
            for (Pixel p: pixel){
                pixelsList.add(p);
            }
            pixArrayList.add(pixelsList);
        }

        for (ArrayList<Pixel> pixels: pixArrayList){
            for (Pixel pix: pixels){
                pix.setRed(255 - pix.getRed());
                pix.setGreen(255 - pix.getGreen());
                pix.setBlue(255 - pix.getBlue());
            }
        }


        return inverted;
    }*/

}
