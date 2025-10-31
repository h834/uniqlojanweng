package wj;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import xl.d0;
import zr.b0;

/* compiled from: BarcodeReaderViewModel.kt */
/* loaded from: classes2.dex */
public final class x extends ms.j implements Function2<xj.a, nk.c, Boolean> {
    public x(y yVar) {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(xj.a aVar, nk.c cVar) {
        boolean z10;
        Boolean bool;
        String i10;
        boolean z11;
        xj.a barcode = aVar;
        nk.c favorite = cVar;
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        Intrinsics.checkNotNullParameter(favorite, "favorite");
        String i11 = o0.i(favorite.f24489e);
        boolean z12 = true;
        if (i11 != null) {
            String str = barcode.f35751c;
            if (str != null && (i10 = o0.i(str)) != null) {
                if (Intrinsics.a(i11, i10) && !favorite.B) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                bool = Boolean.valueOf(z11);
            } else {
                bool = null;
            }
            if (bool != null) {
                z12 = bool.booleanValue();
                return Boolean.valueOf(z12);
            }
        }
        Iterable iterable = barcode.f35758k;
        if (iterable == null) {
            iterable = b0.f39229a;
        }
        Iterable iterable2 = iterable;
        if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
            Iterator it = iterable2.iterator();
            while (it.hasNext()) {
                if (Intrinsics.a(((d0) it.next()).f35844a, favorite.f24494k)) {
                    z10 = true;
                    break;
                }
            }
        }
        z10 = false;
        boolean a10 = Intrinsics.a(barcode.f35749a, favorite.f24485a);
        if (!z10 || !a10) {
            z12 = false;
        }
        return Boolean.valueOf(z12);
    }
}
