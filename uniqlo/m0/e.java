package m0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import l0.d;
import l0.f;
import mp.t;
import s0.k;
import s0.o;

/* compiled from: TypefaceCompat.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final k f23021a;

    /* renamed from: b, reason: collision with root package name */
    public static final w.f<String, Typeface> f23022b;

    /* compiled from: TypefaceCompat.java */
    /* loaded from: classes.dex */
    public static class a extends t {
        public final f.e D0;

        public a(f.e eVar) {
            this.D0 = eVar;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f23021a = new i();
        } else {
            f23021a = new h();
        }
        f23022b = new w.f<>(16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        if (r0.equals(r4) == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(@NonNull Context context, @NonNull d.b bVar, @NonNull Resources resources, int i10, String str, int i11, int i12, f.e eVar, boolean z10) {
        Typeface a10;
        Typeface typeface;
        int i13;
        Handler handler;
        if (bVar instanceof d.e) {
            d.e eVar2 = (d.e) bVar;
            String str2 = eVar2.f22007d;
            a10 = null;
            boolean z11 = false;
            if (str2 != null && !str2.isEmpty()) {
                typeface = Typeface.create(str2, 0);
                Typeface create = Typeface.create(Typeface.DEFAULT, 0);
                if (typeface != null) {
                }
            }
            typeface = null;
            if (typeface != null) {
                if (eVar != null) {
                    eVar.b(typeface);
                }
                return typeface;
            }
            if (!z10 ? eVar == null : eVar2.f22006c == 0) {
                z11 = true;
            }
            if (z10) {
                i13 = eVar2.f22005b;
            } else {
                i13 = -1;
            }
            Handler handler2 = new Handler(Looper.getMainLooper());
            a aVar = new a(eVar);
            s0.f fVar = eVar2.f22004a;
            s0.c cVar = new s0.c(aVar, handler2);
            if (z11) {
                w.f<String, Typeface> fVar2 = s0.k.f30253a;
                String str3 = fVar.f30242e + "-" + i12;
                Typeface typeface2 = s0.k.f30253a.get(str3);
                if (typeface2 != null) {
                    handler2.post(new s0.a(aVar, typeface2));
                    a10 = typeface2;
                } else if (i13 == -1) {
                    k.a a11 = s0.k.a(str3, context, fVar, i12);
                    cVar.a(a11);
                    a10 = a11.f30257a;
                } else {
                    try {
                        try {
                            try {
                                k.a aVar2 = (k.a) s0.k.f30254b.submit(new s0.g(str3, context, fVar, i12)).get(i13, TimeUnit.MILLISECONDS);
                                cVar.a(aVar2);
                                a10 = aVar2.f30257a;
                            } catch (TimeoutException unused) {
                                throw new InterruptedException("timeout");
                            }
                        } catch (InterruptedException e10) {
                            throw e10;
                        } catch (ExecutionException e11) {
                            throw new RuntimeException(e11);
                        }
                    } catch (InterruptedException unused2) {
                        cVar.f30235b.post(new s0.b(cVar.f30234a, -3));
                    }
                }
            } else {
                w.f<String, Typeface> fVar3 = s0.k.f30253a;
                String str4 = fVar.f30242e + "-" + i12;
                Typeface typeface3 = s0.k.f30253a.get(str4);
                if (typeface3 != null) {
                    handler2.post(new s0.a(aVar, typeface3));
                    a10 = typeface3;
                } else {
                    s0.h hVar = new s0.h(cVar);
                    synchronized (s0.k.f30255c) {
                        w.h<String, ArrayList<u0.a<k.a>>> hVar2 = s0.k.f30256d;
                        ArrayList<u0.a<k.a>> orDefault = hVar2.getOrDefault(str4, null);
                        if (orDefault != null) {
                            orDefault.add(hVar);
                        } else {
                            ArrayList<u0.a<k.a>> arrayList = new ArrayList<>();
                            arrayList.add(hVar);
                            hVar2.put(str4, arrayList);
                            s0.i iVar = new s0.i(str4, context, fVar, i12);
                            ThreadPoolExecutor threadPoolExecutor = s0.k.f30254b;
                            s0.j jVar = new s0.j(str4);
                            if (Looper.myLooper() == null) {
                                handler = new Handler(Looper.getMainLooper());
                            } else {
                                handler = new Handler();
                            }
                            threadPoolExecutor.execute(new o(handler, iVar, jVar));
                        }
                    }
                }
            }
        } else {
            a10 = f23021a.a(context, (d.c) bVar, resources, i12);
            if (eVar != null) {
                if (a10 != null) {
                    eVar.b(a10);
                } else {
                    eVar.a(-3);
                }
            }
        }
        if (a10 != null) {
            f23022b.put(b(resources, i10, str, i11, i12), a10);
        }
        return a10;
    }

    public static String b(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }
}
