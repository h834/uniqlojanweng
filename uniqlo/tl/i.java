package tl;

import hj.j;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreModeUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class i<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f31739a;

    public i(d dVar) {
        this.f31739a = dVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        String str;
        String str2;
        double d5;
        ul.b addedItem = (ul.b) obj;
        Intrinsics.checkNotNullParameter(addedItem, "addedItem");
        String str3 = addedItem.f32674c;
        if (str3 == null) {
            str = "";
        } else {
            str = str3;
        }
        String str4 = addedItem.h;
        if (str4 == null) {
            str2 = "";
        } else {
            str2 = str4;
        }
        double d10 = 0.0d;
        Double d11 = addedItem.f32686p;
        if (d11 != null) {
            d5 = d11.doubleValue();
        } else {
            d5 = 0.0d;
        }
        List<j.a> b9 = zr.o.b(new j.a(str, str2, d5, addedItem.f32687q));
        if (d11 != null) {
            d10 = d11.doubleValue();
        }
        this.f31739a.I5(b9, d10, j.b.ADD);
    }
}
