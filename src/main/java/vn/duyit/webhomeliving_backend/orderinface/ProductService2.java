package vn.duyit.webhomeliving_backend.orderinface;

import java.util.List;


import vn.duyit.webhomeliving_backend.dto.ProductDTO2;
public interface ProductService2 {

    List<ProductDTO2> getProductsWithSerial();
}