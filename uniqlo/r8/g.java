package r8;

import com.fastretailing.data.barcodereader.entity.BarcodeHistory;
import com.fastretailing.data.product.InvalidProductException;
import com.fastretailing.data.product.entity.ProductBarcodeReader;
import com.fastretailing.data.product.entity.ProductBarcodeReaderResult;
import com.fastretailing.data.product.entity.ProductBaseSku;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductImage;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class g<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> f29202a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29203b;

    public g(n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> nVar, String str) {
        this.f29202a = nVar;
        this.f29203b = str;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        boolean z10;
        String str;
        ProductSize productSize;
        ProductPld productPld;
        ProductColor productColor;
        String str2;
        String str3;
        Float f10;
        List<ProductImage> main;
        String str4;
        ProductColor productColor2;
        ProductColor productColor3;
        ProductBarcodeReader product = (ProductBarcodeReader) obj;
        Intrinsics.checkNotNullParameter(product, "product");
        if (product.getResult() != null) {
            String productId = product.getResult().getProductId();
            if (productId != null && !kotlin.text.n.k(productId)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                String str5 = this.f29203b;
                n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> nVar = this.f29202a;
                nVar.getClass();
                ProductBarcodeReaderResult result = product.getResult();
                Intrinsics.c(result);
                String productId2 = result.getProductId();
                Intrinsics.c(productId2);
                String l1Id = product.getResult().getL1Id();
                Intrinsics.c(l1Id);
                String l2Id = product.getResult().getL2Id();
                ProductBaseSku repSku = product.getResult().getRepSku();
                if (repSku != null) {
                    str = repSku.getL2Id();
                } else {
                    str = null;
                }
                ProductBaseSku repSku2 = product.getResult().getRepSku();
                if (repSku2 != null) {
                    productSize = repSku2.getSize();
                } else {
                    productSize = null;
                }
                ProductBaseSku repSku3 = product.getResult().getRepSku();
                if (repSku3 != null) {
                    productPld = repSku3.getPld();
                } else {
                    productPld = null;
                }
                ProductBaseSku repSku4 = product.getResult().getRepSku();
                if (repSku4 != null) {
                    productColor = repSku4.getColor();
                } else {
                    productColor = null;
                }
                String name = product.getResult().getName();
                List<ProductColor> colors = product.getResult().getColors();
                if (colors != null && (productColor3 = (ProductColor) zr.z.v(colors)) != null) {
                    str2 = productColor3.getDisplayCode();
                } else {
                    str2 = null;
                }
                ProductListImage listImages = product.getResult().getListImages();
                if (listImages != null && (main = listImages.getMain()) != null) {
                    for (ProductImage productImage : main) {
                        String colorDisplayCode = productImage.getColorDisplayCode();
                        List<ProductColor> colors2 = product.getResult().getColors();
                        if (colors2 != null && (productColor2 = (ProductColor) zr.z.v(colors2)) != null) {
                            str4 = productColor2.getDisplayCode();
                        } else {
                            str4 = null;
                        }
                        if (Intrinsics.a(colorDisplayCode, str4)) {
                            str3 = productImage.getUrl();
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                str3 = null;
                List<ProductColor> colors3 = product.getResult().getColors();
                List<ProductSize> sizes = product.getResult().getSizes();
                List<ProductPld> plds = product.getResult().getPlds();
                String priceGroupSequence = product.getResult().getPriceGroupSequence();
                SalesPriceSummary prices = product.getResult().getPrices();
                if (prices != null) {
                    f10 = Float.valueOf(prices.getPrice());
                } else {
                    f10 = null;
                }
                BarcodeHistory barcodeHistory = new BarcodeHistory(productId2, l1Id, l2Id, str, productSize, productPld, productColor, str5, name, str2, str3, colors3, sizes, plds, priceGroupSequence, f10);
                o7.a aVar = nVar.f29290c;
                return new dr.j(new ir.f(aVar.a(barcodeHistory).d(aVar.b()), new f(nVar, barcodeHistory)));
            }
        }
        return wq.b.i(new InvalidProductException("QR/Barcode Search result is incorrect", 2));
    }
}
