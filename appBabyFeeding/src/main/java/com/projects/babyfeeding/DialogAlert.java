package com.projects.babyfeeding;

import android.app.Dialog;
import android.content.Context;

import androidx.appcompat.app.AlertDialog;

public class DialogAlert {
	
	
	public void newInstance(String title, String content, Context context)
	{

		androidx.appcompat.app.AlertDialog.Builder adb=new AlertDialog.Builder(context);
        adb.setTitle(title) ;
        adb.setIcon(R.drawable.pin);
        adb.setMessage(content);
       
        //adb.setNegativeButton("No", new Listener2());
      //  adb.setPositiveButton("Yes", new Listener1());
        Dialog d= adb.create();
        d.show();
	}
	

}
