package cl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* compiled from: NewWebLoginUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class d<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f7502a;

    public d(b bVar) {
        this.f7502a = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        yr.l lVar = (yr.l) obj;
        Intrinsics.checkNotNullParameter(lVar, "<name for destructuring parameter 0>");
        String str = (String) lVar.f37747a;
        List list = (List) lVar.f37748b;
        String str2 = (String) lVar.f37749c;
        b bVar = this.f7502a;
        q8.a aVar = bVar.f7484s;
        HttpUrl.Companion companion = HttpUrl.f26028k;
        String a10 = bVar.f7485t.a();
        companion.getClass();
        ArrayList K = aVar.K(HttpUrl.Companion.e(a10));
        ArrayList arrayList = new ArrayList(zr.q.i(K));
        Iterator<T> it = K.iterator();
        while (it.hasNext()) {
            arrayList.add(((Cookie) it.next()).toString());
        }
        return bVar.f7475j.b(zr.p.e(str, str2), zr.z.D(arrayList, list)).f(new mk.d(str2, bVar, str));
    }
}
