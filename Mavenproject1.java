/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.mavenproject1;

import java.util.Scanner;
import java.util.Random;
import javax.swing.text.html.HTML;

/**
 *
 * @author bilge
 */
public class Mavenproject1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();
        int bakiye = 500;
        int sayi;
        int tahmin;
        int son = 0;
        boolean devam1 = true;
        while (devam1 == true && bakiye >= 200) {
            System.out.println("Okuducu kumarhanesine hosgeldiniz yapmak istedginiz islemi menuden tuslayin");
            System.out.println("\n 1. Tas Kagit Makas \n 2. Zar atma \n 3. Sayi tahmini \n 4. Bakiye goruntuleme \n 5. Para Yatirma \n 6. Para Cekme \n 7. Cikis");
            int islem = sc.nextInt();
            sc.nextLine();
            switch (islem) {
                case 1:
                    if (bakiye >= 200) {
                        int uWin = 0;
                        int pWin = 0;
                        System.out.println("Haydi tas kagit makas oynayalim basla");
                        for (int i = 1; i < 4; i++) {
                            int pc = rd.nextInt(1, 4);
                            String pcSecim = null;
                            boolean devam2 = true;
                            switch (pc) {
                                case 1:
                                    pcSecim = "tas";
                                    break;
                                case 2:
                                    pcSecim = "kagit";
                                    break;
                                case 3:
                                    pcSecim = "makas";
                                    break;
                                default:
                                    devam2 = false;
                                    break;
                            }
                            System.out.println(i + ". giris");
                            String user = sc.nextLine();
                            int userSecim = 0;
                            switch (user) {
                                case "tas":
                                    userSecim = 1;
                                    break;
                                case "kagit":
                                    userSecim = 2;
                                    break;
                                case "makas":
                                    userSecim = 3;
                                    break;
                                default:
                                    System.out.println("yanlis giris");
                                    devam2 = false;
                                    break;
                            }
                            if (devam2 == true) {
                                System.out.println(pcSecim);
                                if (pc == userSecim) {
                                    System.out.println("bu tur berabere");
                                    uWin++;
                                    pWin++;
                                } else if (pc == 1 && userSecim == 2) {
                                    System.out.println("bu turu sen kazandin");
                                    uWin++;
                                } else if (pc == 2 && userSecim == 3) {
                                    System.out.println("bu turu sen kazandin");
                                    uWin++;
                                } else if (pc == 3 && userSecim == 1) {
                                    System.out.println("bu turu sen kazandin");
                                    uWin++;
                                } else {
                                    System.out.println("bu turu ben kazandim");
                                    pWin++;
                                }

                            }
                        }
                        if (uWin == pWin) {
                            System.out.println("berabere bitti");
                            bakiye = bakiye - 100;
                        } else if (uWin < pWin) {
                            System.out.println("ben kazandim");
                            bakiye = bakiye - 200;
                        } else {
                            System.out.println("sen kazandin");
                            bakiye = bakiye + 200;
                        }
                    } else {
                        System.out.println("olamaz yetersiz bakiye lutfen para yukleyin");
                    }
                    System.out.println("kumara devam etmek icin 1i bitirmek icin 2 yi tuslayin");
                    int bitir = sc.nextInt();
                    if (bitir == 1) {
                        devam1 = true;
                    } else if (bitir == 2) {
                        devam1 = false;
                        System.out.println("gorusuruz");
                    } else {
                        System.out.println("yanlis tuslama yaptiniz ana menuye yonlendiriliyorsunuz");
                        devam1 = true;
                    }

                    break;

                case 2:
                    if (bakiye >= 500) {
                        System.out.println("zar atmaya hosgeldiniz iki zar atilacak ve eger ikiside ayni sayi cikarsa 500 TL kazanacaksiniz (kayip orani ile ayni)");
                        int zar1 = rd.nextInt(1, 7);
                        int zar2 = rd.nextInt(1, 7);
                        System.out.println("1. Zari atmak için bir sayi tuslayin");
                        int zaro = sc.nextInt();
                        System.out.println("1. zar " + zar1 + " ikinci zar icin yine bir sayi tuslayin");
                        int zara = sc.nextInt();
                        if (zar1 == zar2) {
                            System.out.println("zar 2 " + zar2 + " tebrikler hesabiniza 500 TL yatirildi");
                            bakiye = bakiye + 500;
                        } else {
                            System.out.println("zar2 " + zar2 + " maalesef kaybettiniz hesabinizdan 500 TL cekildi");
                            bakiye = bakiye - 500;
                        }
                    } else {
                        System.out.println("olamaz yetersiz bakiye lutfen para yukleyin");
                    }
                    System.out.println("kumara devam etmek icin 1i bitirmek icin 2 yi tuslayin");
                    bitir = sc.nextInt();
                    if (bitir == 1) {
                        devam1 = true;
                    } else if (bitir == 2) {
                        devam1 = false;
                        System.out.println("gorusuruz");
                    } else {
                        System.out.println("yanlis tuslama yaptiniz ana menuye yonlendiriliyorsunuz");
                        devam1 = true;
                    }
                    break;
                case 3:
                    if (bakiye >= 1000) {
                        System.out.println("sayi tahmin oyununa hosgeldiniz 3 hakkiniz var bilirseniz 1000 tl kazaniyorsunuz aksi halde biz kazaniyoruz");
                        for (int j = 1; j < 3; j++) {

                            sayi = rd.nextInt(1, 100);
                            son = sayi;
                            System.out.println(j + ". deneme");
                            tahmin = sc.nextInt();

                            if (tahmin < sayi) {
                                System.out.println("daha buyuk bir sayi soyleyin");
                            } else if (sayi < tahmin) {
                                System.out.println("daha kucuk bir sayi soyleyin");
                            } else {
                                System.out.println("buldunuz");
                                bakiye = bakiye + 1000;
                            }
                        }
                        System.out.println("3. deneme");
                        tahmin = sc.nextInt();
                        if (son == tahmin) {
                            System.out.println("buldunuz");
                            bakiye = bakiye + 1000;
                        } else {
                            System.out.println("bulamadiniz sayi " + son);
                            bakiye = bakiye - 1000;
                        }
                    } else {
                        System.out.println("olamaz yetersiz  bakiye para yukleyin");
                    }
                    System.out.println("kumara devam etmek icin 1i bitirmek icin 2 yi tuslayin");
                    bitir = sc.nextInt();
                    if (bitir == 1) {
                        devam1 = true;
                    } else if (bitir == 2) {
                        devam1 = false;
                        System.out.println("gorusuruz");
                    } else {
                        System.out.println("yanlis tuslama yaptiniz ana menuye yonlendiriliyorsunuz");
                        devam1 = true;
                    }
                    break;
                case 4:
                    System.out.println("bakiyeniz " + bakiye);
                    System.out.println("kumara devam etmek icin 1i bitirmek icin 2 yi tuslayin");
                    bitir = sc.nextInt();
                    if (bitir == 1) {
                        devam1 = true;
                    } else if (bitir == 2) {
                        devam1 = false;
                        System.out.println("gorusuruz");
                    } else {
                        System.out.println("yanlis tuslama yaptiniz ana menuye yonlendiriliyorsunuz");
                        devam1 = true;
                    }
                    break;
                case 5:
                    int yatir = sc.nextInt();
                    if (yatir > 0) {
                        bakiye = bakiye + yatir;
                        System.out.println("yeni bakiye " + bakiye);
                    } else {
                        System.out.println("lutfen 0dan buyuk bir deger giriniz");
                    }
                    System.out.println("kumara devam etmek icin 1i bitirmek icin 2 yi tuslayin");
                    bitir = sc.nextInt();
                    if (bitir == 1) {
                        devam1 = true;
                    } else if (bitir == 2) {
                        devam1 = false;
                        System.out.println("gorusuruz");
                    } else {
                        System.out.println("yanlis tuslama yaptiniz ana menuye yonlendiriliyorsunuz");
                        devam1 = true;
                    }
                    break;
                case 6:
                    int cek = sc.nextInt();
                    if (bakiye > 0 && cek > 0 && bakiye > cek) {
                        bakiye = bakiye - cek;
                        System.out.println("yeni bakiye " + bakiye);
                    } else if (cek < 0) {
                        System.out.println("lutfen 0 dan buyuk bir deger girin");
                    } else {
                        System.out.println("yetersiz bakiye");
                    }
                    System.out.println("kumara devam etmek icin 1i bitirmek icin 2 yi tuslayin");
                    bitir = sc.nextInt();
                    if (bitir == 1) {
                        devam1 = true;
                    } else if (bitir == 2) {
                        devam1 = false;
                        System.out.println("gorusuruz");
                    } else {
                        System.out.println("yanlis tuslama yaptiniz ana menuye yonlendiriliyorsunuz");
                        devam1 = true;
                    }
                    break;
                case 7:
                    System.out.println("gorusuruz");
                    devam1 = false;
                    break;
            }

        }
        if (bakiye < 200) {
            System.out.println("maalesef oyanayack kadar paraniz yok oyuna yeniden baslayiniz");
        }

    }
}
