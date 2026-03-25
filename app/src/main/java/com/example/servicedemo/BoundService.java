package com.example.servicedemo;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import java.util.Random;

public class BoundService extends Service {

    // İstemciye (Activity'ye) vereceğimiz bağlantı nesnesi
    private final IBinder binder = new LocalBinder();

    // Rastgele sayı üretmek için kullanacağımız nesne
    private final Random generator = new Random();

    // Bağlantı sınıfımız
    public class LocalBinder extends Binder {
        BoundService getService() {
            // İstemcinin servisteki public metotlara ulaşabilmesi için servisin kendisini döndürüyoruz
            return BoundService.this;
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        // İstemci bindService() çağırdığında bu metot tetiklenir ve aradaki köprüyü (binder) kurar
        return binder;
    }

    // Hocaya sunumda göstereceğin "İstemcinin servisten istediği veri" kısmı bu metot
    public int getRandomNumber() {
        return generator.nextInt(100);
    }
}