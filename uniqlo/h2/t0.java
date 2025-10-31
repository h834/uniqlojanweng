package h2;

import ag.i;
import android.content.Context;
import android.util.Log;
import android.util.Pair;
import androidx.media3.exoplayer.source.i;
import androidx.media3.exoplayer.source.j;
import com.google.firebase.perf.session.SessionManager;
import se.h;
import yg.i;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class t0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15424a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15425b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15426c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15427d;

    public /* synthetic */ t0(int i10, Object obj, Object obj2, Object obj3) {
        this.f15424a = i10;
        this.f15425b = obj;
        this.f15426c = obj2;
        this.f15427d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        int i10 = this.f15424a;
        Object obj = this.f15427d;
        Object obj2 = this.f15426c;
        Object obj3 = this.f15425b;
        switch (i10) {
            case 0:
                Pair pair = (Pair) obj2;
                a1.this.h.o0(((Integer) pair.first).intValue(), (i.b) pair.second, (Exception) obj);
                return;
            case 1:
                j.a aVar = (j.a) obj3;
                ((androidx.media3.exoplayer.source.j) obj2).V(aVar.f5058a, aVar.f5059b, (t2.k) obj);
                return;
            case 2:
                se.g gVar = (se.g) obj3;
                gVar.getClass();
                gVar.f30743a.execute(new s1.a(16, (Runnable) obj2, (h.b) obj));
                return;
            case 3:
                String str = (String) obj2;
                String str2 = (String) obj;
                xe.q qVar = ((xe.w) obj3).f35645g;
                qVar.getClass();
                try {
                    qVar.f35612d.f38359d.a(str, str2);
                    return;
                } catch (IllegalArgumentException e10) {
                    Context context = qVar.f35609a;
                    if (context != null) {
                        if ((context.getApplicationInfo().flags & 2) != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            throw e10;
                        }
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 4:
                ((i.a) obj3).getClass();
                throw null;
            case 5:
                ((SessionManager) obj3).lambda$setApplicationContext$0((Context) obj2, (vg.a) obj);
                return;
            default:
                xg.d dVar = (xg.d) obj3;
                rg.a aVar2 = xg.d.f35709z;
                dVar.getClass();
                i.b M = yg.i.M();
                M.s();
                yg.i.H((yg.i) M.f10483b, (yg.g) obj2);
                dVar.d(M, (yg.d) obj);
                return;
        }
    }
}
