package p9;

import an.a2;
import an.b2;
import an.c2;
import an.d2;
import an.j1;
import an.r1;
import an.t1;
import an.u1;
import an.v1;
import an.w1;
import an.x1;
import an.y1;
import an.z1;
import android.app.Application;
import cn.b;
import java.util.Iterator;
import java.util.List;
import kj.g3;
import kj.v2;
import kotlin.jvm.internal.Intrinsics;
import r8.t2;

/* compiled from: CardListViewModel_Factory.java */
/* loaded from: classes.dex */
public final class b0 implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27214a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f27215b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f27216c;

    public /* synthetic */ b0(lp.d dVar, lp.d dVar2, int i10) {
        this.f27214a = i10;
        this.f27215b = dVar;
        this.f27216c = dVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[LOOP:0: B:55:0x0182->B:75:?, LOOP_END, SYNTHETIC] */
    @Override // wr.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get() {
        boolean z10;
        String str;
        List L;
        r1 r1Var;
        r1 r1Var2;
        Object obj;
        int i10 = this.f27214a;
        boolean z11 = false;
        Object obj2 = null;
        wr.a aVar = this.f27216c;
        wr.a aVar2 = this.f27215b;
        switch (i10) {
            case 0:
                return new t((h9.q) aVar2.get(), (g9.h) aVar.get());
            case 1:
                r8.y0 remote = (r8.y0) aVar2.get();
                w7.x mapper = (w7.x) aVar.get();
                Intrinsics.checkNotNullParameter(remote, "remote");
                Intrinsics.checkNotNullParameter(mapper, "mapper");
                return new t2(remote, mapper);
            case 2:
                d8.e local = (d8.e) aVar2.get();
                w7.x searchHistoryMapper = (w7.x) aVar.get();
                Intrinsics.checkNotNullParameter(local, "local");
                Intrinsics.checkNotNullParameter(searchHistoryMapper, "searchHistoryMapper");
                return new d8.d(local, searchHistoryMapper);
            case 3:
                q8.a1 regionPreferences = (q8.a1) aVar2.get();
                q8.v0 preferences = (q8.v0) aVar.get();
                Intrinsics.checkNotNullParameter(regionPreferences, "regionPreferences");
                Intrinsics.checkNotNullParameter(preferences, "environmentPreferences");
                Intrinsics.checkNotNullParameter(preferences, "preferences");
                cn.a.f7562a = preferences;
                if (preferences != null) {
                    if (preferences.get() != null) {
                        z11 = true;
                    }
                    if (!z11) {
                        b.c cVar = b.c.f7565a;
                        q8.v0 v0Var = cn.a.f7562a;
                        if (v0Var != null) {
                            cVar.getClass();
                            v0Var.a(b.c.f7566b);
                        } else {
                            Intrinsics.k("preferences");
                            throw null;
                        }
                    }
                    r1.Companion.getClass();
                    r1Var = r1.DEFAULT;
                    if (v2.f21351c[r1Var.ordinal()] == 1) {
                        switch (v2.f21350b[lj.l0.a(regionPreferences).ordinal()]) {
                            case 1:
                                obj = x1.f1814a;
                                break;
                            case 2:
                                obj = z1.f1905a;
                                break;
                            case 3:
                                obj = a2.f1273a;
                                break;
                            case 4:
                                obj = y1.f1867a;
                                break;
                            case 5:
                                obj = t1.f1614a;
                                break;
                            case 6:
                                obj = b2.f1313a;
                                break;
                            case 7:
                                obj = w1.f1769a;
                                break;
                            case 8:
                                obj = v1.f1711a;
                                break;
                            case 9:
                                obj = d2.f1424a;
                                break;
                            case 10:
                                obj = c2.f1372a;
                                break;
                            default:
                                obj = u1.f1652a;
                                break;
                        }
                    } else {
                        if (v2.f21350b[lj.l0.a(regionPreferences).ordinal()] != 1) {
                            r1Var2 = r1.DEFAULT;
                            throw new UnsupportedOperationException("No definition found. brand: " + r1Var2.getCode() + " region: " + lj.l0.a(regionPreferences));
                        }
                        obj = j1.f1522a;
                    }
                    ac.g.h(obj);
                    return obj;
                }
                Intrinsics.k("preferences");
                throw null;
            case 4:
                an.a0 featureFlagsConfiguration = (an.a0) aVar2.get();
                gk.t resourceProvider = (gk.t) aVar.get();
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
                if (g3.f21007a[featureFlagsConfiguration.x().ordinal()] == 1) {
                    return new mk.y(featureFlagsConfiguration, resourceProvider);
                }
                return new mk.x(featureFlagsConfiguration);
            default:
                w7.b apiParameter = (w7.b) aVar2.get();
                Application application = (Application) aVar.get();
                Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
                Intrinsics.checkNotNullParameter(application, "application");
                String[] list = application.getAssets().list("");
                if (list == null) {
                    list = new String[0];
                }
                List fileNames = zr.m.m(list);
                String locale = apiParameter.getLocale();
                Intrinsics.checkNotNullParameter(fileNames, "fileNames");
                Intrinsics.checkNotNullParameter(locale, "locale");
                Iterator it = fileNames.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        String str2 = (String) next;
                        if (kotlin.text.r.q(str2, "product_category_keys", false)) {
                            String str3 = (String) zr.z.v(kotlin.text.r.L(str2, new String[]{"."}));
                            if (str3 != null && (L = kotlin.text.r.L(str3, new String[]{"_"})) != null) {
                                str = (String) zr.z.A(L);
                            } else {
                                str = null;
                            }
                            if (Intrinsics.a(str, locale)) {
                                z10 = true;
                                if (!z10) {
                                    obj2 = next;
                                }
                            }
                        }
                        z10 = false;
                        if (!z10) {
                        }
                    }
                }
                String str4 = (String) obj2;
                if (str4 == null) {
                    return "product_category_keys.json";
                }
                return str4;
        }
    }
}
