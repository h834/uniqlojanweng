package r8;

import com.fastretailing.data.barcodereader.entity.BarcodeHistory;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.InvalidProductException;
import com.fastretailing.data.product.entity.ProductBarcodeReaderResultSpa;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductColorSpa;
import com.fastretailing.data.product.entity.ProductImageSpa;
import com.fastretailing.data.product.entity.ProductListImageSpa;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductPldSpa;
import com.fastretailing.data.product.entity.ProductRepresentative;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.ProductSizeSpa;
import com.fastretailing.data.product.entity.SalesPriceSummarySpa;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class x<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> f29465a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29466b;

    public x(t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> tVar, String str) {
        this.f29465a = tVar;
        this.f29466b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0136  */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        boolean z10;
        String str;
        String str2;
        ProductSize productSize;
        ProductPld productPld;
        ProductColor productColor;
        String str3;
        String str4;
        ProductColorSpa color;
        t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> tVar;
        List list;
        List list2;
        ProductSizeSpa size;
        List list3;
        ProductPldSpa pld;
        List list4;
        SalesPriceSummarySpa prices;
        Float f10;
        SalesPriceSummarySpa.Price base;
        Double value;
        Map<String, ProductImageSpa> main;
        String str5;
        ProductColorSpa color2;
        ProductPldSpa pld2;
        ProductSizeSpa size2;
        SPAResponseT product = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(product, "product");
        if (product.getResult() != null) {
            String productId = ((ProductBarcodeReaderResultSpa) product.getResult()).getProductId();
            if (productId != null && !kotlin.text.n.k(productId)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                String str6 = this.f29466b;
                t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> tVar2 = this.f29465a;
                tVar2.getClass();
                Object result = product.getResult();
                Intrinsics.c(result);
                String productId2 = ((ProductBarcodeReaderResultSpa) result).getProductId();
                Intrinsics.c(productId2);
                List<String> l1Ids = ((ProductBarcodeReaderResultSpa) product.getResult()).getL1Ids();
                if (l1Ids != null) {
                    str = (String) zr.z.t(l1Ids);
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                String str7 = str;
                String l2Id = ((ProductBarcodeReaderResultSpa) product.getResult()).getL2Id();
                ProductRepresentative representative = ((ProductBarcodeReaderResultSpa) product.getResult()).getRepresentative();
                if (representative != null) {
                    str2 = representative.getL2Id();
                } else {
                    str2 = null;
                }
                ProductRepresentative representative2 = ((ProductBarcodeReaderResultSpa) product.getResult()).getRepresentative();
                if (representative2 != null && (size2 = representative2.getSize()) != null) {
                    productSize = com.fastretailing.data.product.entity.local.g.m(size2);
                } else {
                    productSize = null;
                }
                ProductRepresentative representative3 = ((ProductBarcodeReaderResultSpa) product.getResult()).getRepresentative();
                if (representative3 != null && (pld2 = representative3.getPld()) != null) {
                    productPld = com.fastretailing.data.product.entity.local.g.k(pld2);
                } else {
                    productPld = null;
                }
                ProductRepresentative representative4 = ((ProductBarcodeReaderResultSpa) product.getResult()).getRepresentative();
                if (representative4 != null && (color2 = representative4.getColor()) != null) {
                    productColor = com.fastretailing.data.product.entity.local.g.h(color2, null, false);
                } else {
                    productColor = null;
                }
                String name = ((ProductBarcodeReaderResultSpa) product.getResult()).getName();
                ProductColorSpa color3 = ((ProductBarcodeReaderResultSpa) product.getResult()).getColor();
                if (color3 != null) {
                    str3 = color3.getDisplayCode();
                } else {
                    str3 = null;
                }
                ProductListImageSpa images = ((ProductBarcodeReaderResultSpa) product.getResult()).getImages();
                if (images != null && (main = images.getMain()) != null) {
                    ProductColorSpa color4 = ((ProductBarcodeReaderResultSpa) product.getResult()).getColor();
                    if (color4 != null) {
                        str5 = color4.getDisplayCode();
                    } else {
                        str5 = null;
                    }
                    ProductImageSpa productImageSpa = main.get(str5);
                    if (productImageSpa != null) {
                        str4 = productImageSpa.getImage();
                        color = ((ProductBarcodeReaderResultSpa) product.getResult()).getColor();
                        if (color == null) {
                            Intrinsics.checkNotNullParameter(color, "<this>");
                            tVar = tVar2;
                            list = null;
                            list2 = zr.o.b(com.fastretailing.data.product.entity.local.g.h(color, null, false));
                        } else {
                            tVar = tVar2;
                            list = null;
                            list2 = null;
                        }
                        size = ((ProductBarcodeReaderResultSpa) product.getResult()).getSize();
                        if (size == null) {
                            Intrinsics.checkNotNullParameter(size, "<this>");
                            list3 = zr.o.b(com.fastretailing.data.product.entity.local.g.m(size));
                        } else {
                            list3 = list;
                        }
                        pld = ((ProductBarcodeReaderResultSpa) product.getResult()).getPld();
                        if (pld == null) {
                            Intrinsics.checkNotNullParameter(pld, "<this>");
                            list4 = zr.o.b(com.fastretailing.data.product.entity.local.g.k(pld));
                        } else {
                            list4 = list;
                        }
                        String priceGroup = ((ProductBarcodeReaderResultSpa) product.getResult()).getPriceGroup();
                        prices = ((ProductBarcodeReaderResultSpa) product.getResult()).getPrices();
                        if (prices == null && (base = prices.getBase()) != null && (value = base.getValue()) != null) {
                            f10 = Float.valueOf((float) value.doubleValue());
                        } else {
                            f10 = list;
                        }
                        BarcodeHistory barcodeHistory = new BarcodeHistory(productId2, str7, l2Id, str2, productSize, productPld, productColor, str6, name, str3, str4, list2, list3, list4, priceGroup, f10);
                        t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> tVar3 = tVar;
                        o7.a aVar = tVar3.f29401c;
                        return new dr.j(new ir.f(aVar.a(barcodeHistory).d(aVar.b()), new w(tVar3, barcodeHistory)));
                    }
                }
                str4 = null;
                color = ((ProductBarcodeReaderResultSpa) product.getResult()).getColor();
                if (color == null) {
                }
                size = ((ProductBarcodeReaderResultSpa) product.getResult()).getSize();
                if (size == null) {
                }
                pld = ((ProductBarcodeReaderResultSpa) product.getResult()).getPld();
                if (pld == null) {
                }
                String priceGroup2 = ((ProductBarcodeReaderResultSpa) product.getResult()).getPriceGroup();
                prices = ((ProductBarcodeReaderResultSpa) product.getResult()).getPrices();
                if (prices == null) {
                }
                f10 = list;
                BarcodeHistory barcodeHistory2 = new BarcodeHistory(productId2, str7, l2Id, str2, productSize, productPld, productColor, str6, name, str3, str4, list2, list3, list4, priceGroup2, f10);
                t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> tVar32 = tVar;
                o7.a aVar2 = tVar32.f29401c;
                return new dr.j(new ir.f(aVar2.a(barcodeHistory2).d(aVar2.b()), new w(tVar32, barcodeHistory2)));
            }
        }
        return wq.b.i(new InvalidProductException("QR/Barcode Search result is incorrect", 2));
    }
}
