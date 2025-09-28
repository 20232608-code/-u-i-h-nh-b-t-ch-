package model;

import com.example.hbc_adr_btl.PlayGameActivity;

import java.util.ArrayList;

import object.CauDo;
import object.NguoiDung;

public class ChoiGameModels {
    PlayGameActivity c;
    ArrayList<CauDo> arr;
    int cauSo=-1;
    public NguoiDung nguoiDung;


    public ChoiGameModels(PlayGameActivity c) {
        this.c = c;
        nguoiDung = new NguoiDung();
        taoData();
    }
    private void taoData() {
        arr = new ArrayList<>();
//        arr.add(new CauDo("","",""))
        arr.add(new CauDo("", "baocao", "https://3.bp.blogspot.com/-pzQILmYu4Jw/U8ePEjoEW2I/AAAAAAAACq8/QN8KosNpR70/s1600/2014-07-17+00.43.58-1.png"));
        arr.add(new CauDo("", "nguao", "https://lazi.vn/uploads/dhbc/1466667821_ngua-o.jpg" ));
//        arr.add(new CauDo("", "obama", "https://lazi.vn/uploads/dhbc/1514479758_bc2.jpg" ));
//        arr.add(new CauDo("","yeuot","https://i.pinimg.com/originals/bc/78/f2/bc78f2d35cba826e5a24ac8b7d0cb2dd.png"));
//        arr.add(new CauDo("", "bahoa", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/xy-rly.jpg"));
//        arr.add(new CauDo("", "cungcau", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/vdms-vyyfd.jpg"));
//        arr.add(new CauDo("", "cadao", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/vy-uyl.jpg"));
//        arr.add(new CauDo("", "canbang", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/vyym-xywfms.jpg"));
//        arr.add(new CauDo("", "matma", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/nyyje-nyb.jpg"));
//        arr.add(new CauDo("", "neodon", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/mtl-uulwm.jpg"));
//        arr.add(new CauDo("", "giaybac", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/sqyyga-xyjv.jpg"));
//        arr.add(new CauDo("", "hoahau", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/rly-ryyjd.jpg"));
//        arr.add(new CauDo("", "hanhlang", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/ryfmr-oyms.jpg"));
//        arr.add(new CauDo("", "thamthiet", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/eryhn-erqttge.jpg"));
//        arr.add(new CauDo("", "bongbay", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/xlgms-xyha.jpg"));
//        arr.add(new CauDo("", "mynhanngu", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/nab-mryym-msdw.jpg"));
//        arr.add(new CauDo("", "daugau", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/uuyyfd-syygd.jpg"));
//        arr.add(new CauDo("", "chantuong", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/vryym-edwlwgms.jpg"));
//        arr.add(new CauDo("", "hocduong", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/rljv-uudwlwfms.jpg"));
//        arr.add(new CauDo("", "langthang", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/oyms-eryms.jpg" ));
//        arr.add(new CauDo("", "baoham", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/xyl-ryfn.jpg" ));
//        arr.add(new CauDo("", "coloa", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/vllh-oly.jpg" ));
//        arr.add(new CauDo("", "bioi", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/xqh-llhq.jpg" ));
//        arr.add(new CauDo("", "mytam", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/nab-eyyn.jpg" ));
//        arr.add(new CauDo("", "chanthanh", "https://e.gamevui.vn/web/2014/10/batchu/assets/pics/vryym-eryfmr.jpg" ));
    }
    public CauDo layCauDo(){
        cauSo++;
        if (cauSo>=arr.size()){
            cauSo=arr.size()-1;
        }
        return arr.get(cauSo);
    }
    public void layThongTin(){
        nguoiDung.getTT(c);
    }
    public void luuThongTin(){
        nguoiDung.saveTT(c);
    }
}
