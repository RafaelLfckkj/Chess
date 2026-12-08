package piece;

import main.Board;
import main.GamePanel;
import main.Type;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

import static jdk.xml.internal.SecuritySupport.getResourceAsStream;

public class piece {

    public Type type;
    public BufferedImage image;
    public int x, y;
    public int col, row, preCol, preRow;
    public int color;
    public boolean moved, twoStepped;

    public piece hittingP;



    public piece(int color, int col, int row){
        this.color = color;
        this.col = col;
        this.row = row;
        x = getX(col);
        y = getX(row);
        preCol = col;
        preRow = row;
    }

    public BufferedImage getImage(String imagePath){
        BufferedImage image = null;

        try{
            image = ImageIO.read(getClass().getResourceAsStream(imagePath + ".png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return image;
    }

    public int getX(int col) {
        return col * Board.SQUARE_SIZE;
    }

    public int getY(int row) {
        return row * Board.SQUARE_SIZE;
    }

    public int getCol(int x){
        return (x + Board.RALF_SQUARE_SIZE) / Board.SQUARE_SIZE;
    }

    public int getRow(int x){
        return (y + Board.RALF_SQUARE_SIZE) / Board.SQUARE_SIZE;
    }

    public int getIndex(){
        for(int index = 0; index < GamePanel.simPieces.size(); index++){
            if(GamePanel.simPieces.get(index) == this){
                return index;
            }
        }
        return 0;
    }

    public void updatePosition(){

        //To check En Passant
        if(type == Type.PAWN){
            if(Math.abs(row - preRow) == 2){
                twoStepped = true;
            }
        }

        x = getX(col);
        y = getY(row);
        preCol = getCol(x);
        preRow = getRow(y);
        moved = true;
    }

    public void resetPosition(){
        col = preCol;
        row = preRow;
        x = getX(col);
        y = getY(row);
    }

    public boolean canMove(int targetCol, int targetRow){
        return false;
    }

    public boolean isWithinBoard(int targetCol, int targetRow){
        if(targetCol >= 0 && targetCol <= 7 && targetRow >= 0 && targetRow <= 7){
            return true;
        }
        return false;
    }

    public boolean isSameSquare(int targetCol, int targetRow){
        if(targetCol == preCol && targetRow == preRow){
            return true;
        }
        return false;
    }

    public piece getHittingP(int targetCol, int targetRow){
        for(piece piece : GamePanel.simPieces){
            if (piece.col == targetCol && piece.row == targetRow && piece != this){
                return piece;
            }
        }
        return null;
    }

    public boolean isValidSquare(int targetCol, int targetRow){

        hittingP = getHittingP(targetCol, targetRow);

        if(hittingP == null){ // this square is vacant
            return true;
        }else{ // this square is occupied
            if(hittingP.color != this.color){ //If the color is different, it can be captured
                return true;
            }else{
                hittingP = null;
            }
        }

        return false;
    }

    public boolean pieceIsOnStraightLine(int targetCol, int targetRow){
        //When this piece is moving to the left
        for(int c = preCol-1; c > targetCol; c--){
            for(piece piece: GamePanel.simPieces){
                if(piece.col == c && piece.row == targetRow){
                    hittingP = piece;
                    return true;
                }
            }
        }

        //When this piece is moving to the right
        for(int c = preCol+1; c < targetCol; c++){
            for(piece piece: GamePanel.simPieces){
                if(piece.col == c && piece.row == targetRow){
                    hittingP = piece;
                    return true;
                }
            }
        }

        //When this piece is moving to the up
        for(int r = preRow-1; r > targetRow; r--){
            for(piece piece: GamePanel.simPieces){
                if(piece.col == targetCol && piece.row == r){
                    hittingP = piece;
                    return true;
                }
            }
        }



        //When this piece is moving to the down
        for(int r = preRow+1; r < targetRow; r++){
            for(piece piece: GamePanel.simPieces){
                if(piece.col == targetCol && piece.row == r){
                    hittingP = piece;
                    return true;
                }
            }
        }

        return false;
    }

    public  boolean pieceIsOnDiahonLine(int targetCol, int targetRow){

        if(targetRow < preRow){
            //up left
            for(int c = preCol-1; c > targetCol; c--){
                int diff = Math.abs(c - preCol);
                for(piece piece : GamePanel.simPieces){
                    if(piece.col == c && piece.row == preRow - diff){
                        hittingP = piece;
                        return true;
                    }
                }
            }

            //up right
            for(int c = preCol+1; c < targetCol; c++){
                int diff = Math.abs(c - preCol);
                for(piece piece : GamePanel.simPieces){
                    if(piece.col == c && piece.row == preRow - diff){
                        hittingP = piece;
                        return true;
                    }
                }
            }
        }


        if(targetRow > preRow){
            //down left
            for(int c = preCol-1; c > targetCol; c--){
                int diff = Math.abs(c - preCol);
                for(piece piece : GamePanel.simPieces){
                    if(piece.col == c && piece.row == preRow + diff){
                        hittingP = piece;
                        return true;
                    }
                }
            }

            //down right

            for(int c = preCol+1; c < targetCol; c++){
                int diff = Math.abs(c - preCol);
                for(piece piece : GamePanel.simPieces){
                    if(piece.col == c && piece.row == preRow + diff){
                        hittingP = piece;
                        return true;
                    }
                }
            }


        }

        return false;
    }

    public void draw(Graphics2D g2){
        g2.drawImage(image, x, y, Board.SQUARE_SIZE, Board.SQUARE_SIZE, null);
    }
}
