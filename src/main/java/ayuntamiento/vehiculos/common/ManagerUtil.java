/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ayuntamiento.vehiculos.common;

import ayuntamiento.vehiculos.app.App;
import java.io.IOException;

/**
 *
 * @author Ramón Iglesias
 */
public class ManagerUtil {
    
    private static String dirFormer = "login";
    private static String titleFormer = "Login";
    
    private static String dirCurrent = "login";
    private static String titleCurrent = "Login";
    
    public static void setDirFormer(String dir){ ManagerUtil.dirFormer = dir; }
    public static String getDirFormer() { return dirFormer; }
    
    public static void setTitleFormer(String title){ ManagerUtil.titleFormer = title; }
    public static String getTitleFormer() { return titleFormer; }
    
    public static void setDirCurrent(String dir){ ManagerUtil.dirCurrent = dir; }
    public static String getDirCurrent() { return dirCurrent; }
    
    public static void setTitleCurrent(String title){ ManagerUtil.titleCurrent = title; }
    public static String getTitleCurrent() { return titleCurrent; }
    
    
    
    public static void moveTo(String fxml, String title) throws IOException{
        setDirFormer(getDirCurrent());
        setTitleFormer(getTitleCurrent());
        setDirCurrent(fxml);
        setTitleCurrent(title);
                       
        App.setRoot(fxml, title);
        
    }
    
    public static void goBack() throws IOException{
        
        
        App.setRoot(getDirFormer(), getTitleFormer());
        String temp = getDirCurrent();
        String remp = getTitleCurrent();
        setDirCurrent(getDirFormer());
        setTitleCurrent(getTitleFormer());
        
        if(!"home".equals(temp)){
            setDirFormer("home");
            setTitleFormer("Inicio");
        }
    }
    
}
