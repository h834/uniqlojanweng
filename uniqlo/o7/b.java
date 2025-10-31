package o7;

import android.webkit.CookieManager;
import com.fastretailing.data.preferences.entity.StoreMode;
import gl.h;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jk.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import r8.n;
import r8.t;
import r9.w;
import s9.k;
import sj.f;
import wl.e0;
import y9.g;
import zl.d3;
import zr.b0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25627a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25628b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f25627a = i10;
        this.f25628b = obj;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f25627a;
        Object obj = this.f25628b;
        switch (i10) {
            case 0:
                d this$0 = (d) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                ((List) this$0.f25634c.getValue()).clear();
                String j10 = this$0.f25633b.j((List) this$0.f25634c.getValue());
                Intrinsics.checkNotNullExpressionValue(j10, "toJson(...)");
                a0.a.r(this$0.f25632a, "barcode_reader_products", j10);
                return;
            case 1:
                y7.d this$02 = (y7.d) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                List<String> e10 = this$02.f36719b.e();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> it = e10.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    CookieManager cookieManager = this$02.f36718a;
                    if (hasNext) {
                        String next = it.next();
                        linkedHashMap.put(next, cookieManager.getCookie(next));
                    } else {
                        cookieManager.removeAllCookies(null);
                        cookieManager.flush();
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            String str = (String) entry.getKey();
                            String str2 = (String) entry.getValue();
                            if (str2 != null) {
                                Iterator it2 = r.L(str2, new String[]{";"}).iterator();
                                while (it2.hasNext()) {
                                    cookieManager.setCookie(str, (String) it2.next());
                                }
                            }
                        }
                        cookieManager.flush();
                        return;
                    }
                }
            case 2:
                n this$03 = (n) obj;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                this$03.u.c(b0.f39229a);
                return;
            case 3:
                t this$04 = (t) obj;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                this$04.D.c(b0.f39229a);
                return;
            case 4:
                w this$05 = (w) obj;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                this$05.K.c(g.f36739a);
                return;
            case 5:
                k this$06 = (k) obj;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                this$06.z();
                return;
            case 6:
                f this$07 = (f) obj;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                this$07.f30848p.U0();
                return;
            case 7:
                gk.a this$08 = (gk.a) obj;
                Intrinsics.checkNotNullParameter(this$08, "this$0");
                this$08.E5();
                return;
            case 8:
                j this$09 = (j) obj;
                Intrinsics.checkNotNullParameter(this$09, "this$0");
                this$09.E5();
                return;
            case 9:
                h this$010 = (h) obj;
                Intrinsics.checkNotNullParameter(this$010, "this$0");
                this$010.E5();
                return;
            case 10:
                kl.b this$011 = (kl.b) obj;
                Intrinsics.checkNotNullParameter(this$011, "this$0");
                this$011.E5();
                return;
            case 11:
                tl.d this$012 = (tl.d) obj;
                Intrinsics.checkNotNullParameter(this$012, "this$0");
                this$012.f31729l = new StoreMode("", "", 0L);
                return;
            case 12:
                e0 this$013 = (e0) obj;
                Intrinsics.checkNotNullParameter(this$013, "this$0");
                this$013.E5();
                return;
            default:
                d3 this$014 = (d3) obj;
                Intrinsics.checkNotNullParameter(this$014, "this$0");
                this$014.E5();
                return;
        }
    }
}
