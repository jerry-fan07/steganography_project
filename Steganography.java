import java.awt.*;
import java.util.ArrayList;

public class Steganography {

    public static void main(String[] args){
        /*Picture beach = new Picture("beach.jpg");
        beach.explore();
        Picture copy = testClearLow(beach);
        copy.explore();*/

        /* 
        Picture beach2 = new Picture("beach.jpg");
        beach2.explore();
        Picture copy2 = testSetLow(beach2, Color.PINK);
        copy2.explore(); 

        Picture copy3 = revealPicture(copy2);
        copy3.explore();
        */


        Picture sourcePix = new Picture("beach.jpg");
        Picture secretPix = new Picture("flower1.jpg");


        if (canHide(sourcePix, secretPix)){
            Picture test = hidePicture(sourcePix, secretPix, 50, 50);
            test.explore();
            Picture revealed = revealPicture(test);
            revealed.explore();
        }
        else{
            System.out.println("cannot hide");
        }

        
        
    }

    public static void clearLow(Pixel p){
        p.setRed((p.getRed() /4) *4);
        p.setBlue((p.getBlue() /4) *4);
        p.setGreen((p.getGreen() /4) *4);
    }

    public static Picture testClearLow(Picture p){
        Picture copy = new Picture(p);
        for (int i=0; i< copy.getHeight(); i++){
            for (int j=0; j< copy.getWidth(); j++){
                clearLow(copy.getPixel(j, i));
            }
        }
        return copy;
    }
    // 1110 1010, 1010 1100, 0101 1100 source
    // 0111 1000, 0010 0010, 1100 0100 secret
    // 1110 1001, 1010 1100, 0101 1111 combined
    // 0110 1001, 0010 1100, 1101 1111 revealed


    public static void setLow(Pixel p, Color c){
        clearLow(p);
        p.setRed(p.getRed() + (c.getRed() / 64));
        p.setGreen(p.getGreen() + (c.getGreen() / 64));
        p.setBlue(p.getBlue() + (c.getBlue() / 64));
        
    }

    public static Picture testSetLow(Picture pic, Color c){
        Picture copy = new Picture(pic);
        for (int i = 0; i < copy.getHeight(); i++){
            for (int j = 0; j < copy.getWidth(); j++){
                setLow(copy.getPixel(j, i), c);
            }
        }
        return copy;
    }

	public static Picture revealPicture(Picture hidden) {
		Picture copy = new Picture(hidden);
		Pixel[][] pixels = copy.getPixels2D();
		Pixel[][] source = hidden.getPixels2D();
		for (int r = 0; r < pixels.length; r++) {
			for (int c = 0; c < pixels[0].length; c++) {
				Color col = source[r][c].getColor();
				pixels[r][c].setRed(pixels[r][c].getRed() % 64 + col.getRed() % 4 * 64);
				pixels[r][c].setBlue(pixels[r][c].getBlue() % 64 + col.getBlue() % 4 * 64);
				pixels[r][c].setGreen(pixels[r][c].getGreen() % 64 + col.getGreen() % 4 * 64);
			}
		}
		return copy;
	}

    public static boolean canHide(Picture source, Picture secret){
        return secret.getWidth() <= source.getWidth() && secret.getHeight() <= source.getHeight();


    }

    public static Picture hidePicture(Picture source, Picture secret){
        if (!canHide(source, secret)){
            return null;
        }

        Picture hiddenPicture = new Picture(source);

        Pixel[][] sourcePixels = hiddenPicture.getPixels2D();
        Pixel[][] secretPixels = secret.getPixels2D();

        for (int i =0; i < secretPixels.length; i++){
            for (int j = 0; j < secretPixels[i].length; j++){
                setLow(sourcePixels[i][j], secretPixels[i][j].getColor());
            }
        }

        return hiddenPicture;

    }

    public static Picture hidePicture(Picture source, Picture secret, int startRow, int startColumn){
        if (!canHide(source, secret)){
            return null;
        }
        
        Picture hiddenPicture = new Picture(source);

        Pixel[][] sourcePix = hiddenPicture.getPixels2D();
        Pixel[][] secretPix = secret.getPixels2D();

        for (int i = startRow; i < startRow + secretPix.length; i++){
            for (int j = startColumn; j < startColumn + secretPix[i-startRow].length; j++){
                setLow(sourcePix[i][j], secretPix[i-startRow][j-startColumn].getColor());
            }
        }
        return hiddenPicture;
    }

    public static boolean isSame(Picture pic1, Picture pic2){
        Pixel[][] picArray1 = pic1.getPixels2D();
        Pixel[][] picArray2 = pic2.getPixels2D();
        for (int i = 0; i < picArray1.length; i++){
            for (int j = 0; j< picArray1.length; j++){
                if (picArray1[i][j] != picArray2[i][j]){
                    return false;
                }
            }
        }
        if (pic1.getHeight() != pic2.getHeight() || pic1.getWidth() != pic2.getWidth()){
            return false;
        }
        return true;
    }
        
    public static ArrayList<Point> findDifferences(Picture pic1, Picture pic2){
        ArrayList<Point> differencesList = new ArrayList<Point>();

        Pixel[][] picArray1 = pic1.getPixels2D();
        Pixel[][] picArray2 = pic2.getPixels2D();
        for (int i = 0; i < picArray1.length; i++){
            for (int j = 0; j< picArray1.length; j++){
                if (picArray1[i][j] != picArray2[i][j]){
                    differencesList.add(new Point(i, j));
                }
            }
        }
        return differencesList;
    }

    public static Picture showDifferentArea(Picture p, ArrayList<Point> list){
        Picture copy = new Picture(p);
        Pixel[][] picArray = copy.getPixels2D();
        for (int i = 0; i < list.size(); i++){
            picArray[(int)(list.get(i)).getX()][(int)list.get(i).getY()].setRed(0);
            picArray[(int)(list.get(i)).getX()][(int)list.get(i).getY()].setBlue(0);
            picArray[(int)(list.get(i)).getX()][(int)list.get(i).getY()].setGreen(0);
        }
        return copy;    
    }

    public static ArrayList<Integer> encodeString(String s){
        s = s.toUpperCase();
        String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        ArrayList<Integer> result = new ArrayList<Integer>();
        for (int i = 0; i < s.length(); i++){
            if (s.substring(i, i+1).equals(" ")){
                result.add(27);
            }
            else{
                result.add(alpha.indexOf(s.substring(i, i+1))+1);
            }
        }
        result.add(0);
        return result;
    }

    public static String decodeString(ArrayList<Integer> codes){ //private
        String result = "";
        String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        for (int i = 0; i < codes.size(); i++){
            if (codes.get(i) == 27){
                result = result + " ";
            }
            else{
                result = result + alpha.substring(codes.get(i)-1, codes.get(i));
            }
        }
        return result;
    }

    public static int[] getBitPairs(int num){ //private
        int[] bits = new int[3];
        int code = num;
        for (int i = 0; i < 3; i++){
            bits[i] = code % 4;
            code = code / 4;
        }
        return bits;
    }

    public static Picture hideText(Picture source, String s){
        Picture hidden = new Picture(source);
        ArrayList<Integer> list = encodeString(s);
        Pixel[][] picArray = hidden.getPixels2D();

   
        for (int i = 0; i < hidden.getHeight(); i++){
            for (int j = 0; i < hidden.getWidth(); j++){
                while (i*j+j <= list.size()){
                    clearLow(picArray[i][j]);
                    int[] colors = getBitPairs(list.get(i*j+j));
                    picArray[i][j].setRed(picArray[i][j].getRed()+colors[1]);
                    picArray[i][j].setGreen(picArray[i][j].getGreen()+colors[2]);
                    picArray[i][j].setBlue(picArray[i][j].getBlue()+colors[3]);
                }
            }
        }
        return hidden;
    }

    public static String revealText(Picture source){
        Pixel[][] picArray = source.getPixels2D();
        ArrayList<Integer> list = new ArrayList<Integer>();
        for (int i = 0; i < source.getHeight(); i++){
            for (int j = 0; j < source.getWidth(); j++){
                int[] colors = {(picArray[i][j].getRed() % 4), (picArray[i][j].getGreen() % 4), (picArray[i][j].getBlue() % 4)};
                int value = colors[1] * 16 + colors[2] * 4 + colors[3];
                if (value == 0){
                    break;
                }
                else {
                    list.add(value);
                }
            }
        }
        String s = decodeString(list);
        return s;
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
}