package j2;

import android.text.TextUtils;
import androidx.media3.exoplayer.audio.a;
import com.google.firebase.installations.FirebaseInstallationsException;
import d2.y;
import ig.c;
import java.io.IOException;
import java.util.Iterator;
import n6.s;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17688a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f17689b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17690c;

    public /* synthetic */ e(int i10, Object obj, boolean z10) {
        this.f17688a = i10;
        this.f17690c = obj;
        this.f17689b = z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        s a10;
        ig.a c10;
        boolean z10;
        ig.a f10;
        boolean z11;
        boolean z12;
        boolean z13;
        switch (this.f17688a) {
            case 0:
                a.C0041a c0041a = (a.C0041a) this.f17690c;
                c0041a.getClass();
                int i10 = y.f11361a;
                c0041a.f4469b.l(this.f17689b);
                return;
            default:
                com.google.firebase.installations.a aVar = (com.google.firebase.installations.a) this.f17690c;
                boolean z14 = this.f17689b;
                Object obj = com.google.firebase.installations.a.f9908m;
                aVar.getClass();
                Object obj2 = com.google.firebase.installations.a.f9908m;
                synchronized (obj2) {
                    fe.f fVar = aVar.f9909a;
                    fVar.a();
                    a10 = s.a(fVar.f13782a);
                    try {
                        c10 = aVar.f9911c.c();
                    } finally {
                        if (a10 != null) {
                            a10.d();
                        }
                    }
                }
                try {
                    boolean z15 = true;
                    if (c10.f() == c.a.REGISTER_ERROR) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        if (c10.f() == c.a.UNREGISTERED) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (!z13) {
                            if (!z14 && !aVar.f9912d.b(c10)) {
                                return;
                            }
                            f10 = aVar.c(c10);
                            synchronized (obj2) {
                                fe.f fVar2 = aVar.f9909a;
                                fVar2.a();
                                a10 = s.a(fVar2.f13782a);
                                try {
                                    aVar.f9911c.b(f10);
                                    if (a10 != null) {
                                        a10.d();
                                    }
                                } finally {
                                    if (a10 != null) {
                                        a10.d();
                                    }
                                }
                            }
                            synchronized (aVar) {
                                if (aVar.f9918k.size() != 0 && !TextUtils.equals(c10.f16980b, f10.f16980b)) {
                                    Iterator it = aVar.f9918k.iterator();
                                    while (it.hasNext()) {
                                        ((hg.a) it.next()).a();
                                    }
                                }
                            }
                            if (f10.f() == c.a.REGISTERED) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                String str = f10.f16980b;
                                synchronized (aVar) {
                                    aVar.f9917j = str;
                                }
                            }
                            if (f10.f() == c.a.REGISTER_ERROR) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                FirebaseInstallationsException.a aVar2 = FirebaseInstallationsException.a.BAD_CONFIG;
                                aVar.g(new FirebaseInstallationsException());
                                return;
                            }
                            c.a aVar3 = c.a.NOT_GENERATED;
                            c.a aVar4 = f10.f16981c;
                            if (aVar4 != aVar3 && aVar4 != c.a.ATTEMPT_MIGRATION) {
                                z15 = false;
                            }
                            if (z15) {
                                aVar.g(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                return;
                            } else {
                                aVar.h(f10);
                                return;
                            }
                        }
                    }
                    f10 = aVar.f(c10);
                    synchronized (obj2) {
                    }
                } catch (FirebaseInstallationsException e10) {
                    aVar.g(e10);
                    return;
                }
                break;
        }
    }
}
