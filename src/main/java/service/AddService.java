package service;

import addto.AddDTO;

public class AddService {
    public void getadd(AddDTO obj) throws Exception{
        if(obj.getNum1()<0 || obj.getNum2() <0) throw new Exception("Negetive number not allowed");
        else
            obj.setResult(obj.getNum1()+ obj.getNum2());

    }
}
