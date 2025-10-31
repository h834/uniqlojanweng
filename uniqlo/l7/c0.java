package l7;

import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;

/* compiled from: AccountDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class c0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0<Object, Object> f22236a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22237b;

    public c0(e0<Object, Object> e0Var, String str) {
        this.f22236a = e0Var;
        this.f22237b = str;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        boolean z10;
        String str;
        wq.b bVar;
        wq.d dVar;
        st.d<T> result = (st.d) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        rt.z<T> zVar = result.f31366a;
        boolean z11 = true;
        boolean z12 = false;
        if (result.f31367b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        e0<Object, Object> e0Var = this.f22236a;
        if (!z10 && zVar != null) {
            Response response = zVar.f30223a;
            int i10 = response.f26130d;
            if (i10 != 302 && i10 != 303) {
                return wq.b.i(e0Var.f22256g.c(result));
            }
            TreeMap l10 = response.f26132f.l();
            List list = (List) l10.get("Location");
            if (list != null) {
                str = (String) zr.z.t(list);
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            List list2 = (List) l10.get("Set-Cookie");
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str2 = (String) it.next();
                        Intrinsics.c(str2);
                        if (Intrinsics.a(zr.z.v(kotlin.text.r.L(str2, new String[]{";"})), "mergeNotifyFlag=merged")) {
                            break;
                        }
                    } else {
                        z11 = false;
                        break;
                    }
                }
                e0Var.f22258j.c(new yr.l<>(this.f22237b, list2, str));
                z12 = z11;
            }
            if (z12) {
                bVar = e0Var.h.d();
            } else {
                e0Var.getClass();
                bVar = dr.f.f12276a;
                Intrinsics.c(bVar);
            }
            if (z12) {
                dVar = e0Var.h.z();
            } else {
                e0Var.getClass();
                dVar = dr.f.f12276a;
                Intrinsics.c(dVar);
            }
            return bVar.c(dVar);
        }
        return wq.b.i(e0Var.f22256g.c(result));
    }
}
