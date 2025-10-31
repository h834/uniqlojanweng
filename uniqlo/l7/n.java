package l7;

import java.util.List;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.Response;

/* compiled from: AccountDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class n<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p<Object, Object> f22289a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22290b;

    public n(p<Object, Object> pVar, String str) {
        this.f22289a = pVar;
        this.f22290b = str;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        boolean z10;
        rt.z<T> zVar;
        Response response;
        Headers headers;
        String str;
        st.d<T> dVar = (st.d) obj;
        if (dVar.f31367b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        p<Object, Object> pVar = this.f22289a;
        if (!z10 && (zVar = dVar.f31366a) != null && (headers = (response = zVar.f30223a).f26132f) != null) {
            if (response.f26130d == 302) {
                TreeMap l10 = headers.l();
                List list = (List) l10.get("Location");
                if (list != null) {
                    str = (String) zr.z.t(list);
                } else {
                    str = null;
                }
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                List<String> list2 = (List) l10.get("Set-Cookie");
                if (list2 != null) {
                    for (String str3 : list2) {
                        Intrinsics.c(str3);
                        String str4 = (String) zr.z.v(kotlin.text.r.L(str3, new String[]{";"}));
                        if (str4 != null && kotlin.text.n.p(str4, "basketId")) {
                            str2 = ((String[]) kotlin.text.r.L(str4, new String[]{"="}).toArray(new String[0]))[1];
                        }
                    }
                    pVar.f22305j.c(new yr.l<>(this.f22290b, list2, str));
                }
                return pVar.h.g(str2);
            }
            return wq.b.i(pVar.f22303g.b(dVar));
        }
        return wq.b.i(pVar.f22303g.b(dVar));
    }
}
