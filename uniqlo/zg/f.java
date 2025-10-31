package zg;

import android.content.Context;
import re.a;
import re.k;
import re.r;

/* compiled from: LibraryVersionComponent.java */
/* loaded from: classes2.dex */
public final class f {

    /* compiled from: LibraryVersionComponent.java */
    /* loaded from: classes2.dex */
    public interface a<T> {
        String d(Context context);
    }

    public static re.a<?> a(String str, String str2) {
        zg.a aVar = new zg.a(str, str2);
        a.C0409a a10 = re.a.a(d.class);
        a10.f29624e = 1;
        a10.f29625f = new a1.b(aVar, 0);
        return a10.b();
    }

    public static re.a<?> b(final String str, final a<Context> aVar) {
        a.C0409a a10 = re.a.a(d.class);
        a10.f29624e = 1;
        a10.a(k.b(Context.class));
        a10.f29625f = new re.d() { // from class: zg.e
            @Override // re.d
            public final Object g(r rVar) {
                return new a(str, aVar.d((Context) rVar.a(Context.class)));
            }
        };
        return a10.b();
    }
}
