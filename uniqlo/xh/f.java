package xh;

import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.regex.Pattern;

/* compiled from: DecodeFormatManager.java */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f35733a = Pattern.compile(",");

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f35734b;

    static {
        EnumSet of2 = EnumSet.of(sh.a.QR_CODE);
        EnumSet of3 = EnumSet.of(sh.a.DATA_MATRIX);
        EnumSet of4 = EnumSet.of(sh.a.AZTEC);
        EnumSet of5 = EnumSet.of(sh.a.PDF_417);
        EnumSet of6 = EnumSet.of(sh.a.UPC_A, sh.a.UPC_E, sh.a.EAN_13, sh.a.EAN_8, sh.a.RSS_14, sh.a.RSS_EXPANDED);
        EnumSet of7 = EnumSet.of(sh.a.CODE_39, sh.a.CODE_93, sh.a.CODE_128, sh.a.ITF, sh.a.CODABAR);
        EnumSet copyOf = EnumSet.copyOf((Collection) of6);
        copyOf.addAll(of7);
        HashMap hashMap = new HashMap();
        f35734b = hashMap;
        hashMap.put("ONE_D_MODE", copyOf);
        hashMap.put("PRODUCT_MODE", of6);
        hashMap.put("QR_CODE_MODE", of2);
        hashMap.put("DATA_MATRIX_MODE", of3);
        hashMap.put("AZTEC_MODE", of4);
        hashMap.put("PDF417_MODE", of5);
    }
}
