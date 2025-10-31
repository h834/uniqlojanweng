package d2;

import android.os.Bundle;
import androidx.media3.common.d;
import java.util.ArrayList;
import xd.n0;
import xd.t;

/* compiled from: BundleableUtil.java */
/* loaded from: classes.dex */
public final class a {
    public static n0 a(d.a aVar, ArrayList arrayList) {
        t.b bVar = xd.t.f35504b;
        t.a aVar2 = new t.a();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Bundle bundle = (Bundle) arrayList.get(i10);
            bundle.getClass();
            aVar2.b(aVar.e(bundle));
        }
        return aVar2.e();
    }
}
