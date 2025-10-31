package u5;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PathMeasure;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import mt.x;

/* compiled from: LottieCompositionFactory.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f32064a = new HashMap();

    /* compiled from: LottieCompositionFactory.java */
    /* loaded from: classes.dex */
    public class a implements l<u5.c> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f32065a;

        public a(String str) {
            this.f32065a = str;
        }

        @Override // u5.l
        public final void onResult(u5.c cVar) {
            d.f32064a.remove(this.f32065a);
        }
    }

    /* compiled from: LottieCompositionFactory.java */
    /* loaded from: classes.dex */
    public class b implements l<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f32066a;

        public b(String str) {
            this.f32066a = str;
        }

        @Override // u5.l
        public final void onResult(Throwable th2) {
            d.f32064a.remove(this.f32066a);
        }
    }

    /* compiled from: LottieCompositionFactory.java */
    /* loaded from: classes.dex */
    public class c implements Callable<o<u5.c>> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ u5.c f32067a;

        public c(u5.c cVar) {
            this.f32067a = cVar;
        }

        @Override // java.util.concurrent.Callable
        public final o<u5.c> call() {
            return new o<>(this.f32067a);
        }
    }

    public static q<u5.c> a(String str, Callable<o<u5.c>> callable) {
        u5.c cVar;
        if (str == null) {
            cVar = null;
        } else {
            cVar = z5.g.f38068b.f38069a.get(str);
        }
        if (cVar != null) {
            return new q<>(new c(cVar));
        }
        HashMap hashMap = f32064a;
        if (str != null && hashMap.containsKey(str)) {
            return (q) hashMap.get(str);
        }
        q<u5.c> qVar = new q<>(callable);
        if (str != null) {
            a aVar = new a(str);
            synchronized (qVar) {
                if (qVar.f32159d != null && qVar.f32159d.f32152a != null) {
                    aVar.onResult(qVar.f32159d.f32152a);
                }
                qVar.f32156a.add(aVar);
            }
            b bVar = new b(str);
            synchronized (qVar) {
                if (qVar.f32159d != null && qVar.f32159d.f32153b != null) {
                    bVar.onResult(qVar.f32159d.f32153b);
                }
                qVar.f32157b.add(bVar);
            }
            hashMap.put(str, qVar);
        }
        return qVar;
    }

    public static o<u5.c> b(InputStream inputStream, String str) {
        try {
            x b9 = mt.s.b(mt.s.g(inputStream));
            String[] strArr = f6.c.f13593e;
            return c(new f6.d(b9), str, true);
        } finally {
            g6.g.b(inputStream);
        }
    }

    public static o c(f6.d dVar, String str, boolean z10) {
        try {
            try {
                u5.c a10 = e6.q.a(dVar);
                if (str != null) {
                    z5.g.f38068b.f38069a.put(str, a10);
                }
                o oVar = new o(a10);
                if (z10) {
                    g6.g.b(dVar);
                }
                return oVar;
            } catch (Exception e10) {
                o oVar2 = new o(e10);
                if (z10) {
                    g6.g.b(dVar);
                }
                return oVar2;
            }
        } catch (Throwable th2) {
            if (z10) {
                g6.g.b(dVar);
            }
            throw th2;
        }
    }

    public static o<u5.c> d(ZipInputStream zipInputStream, String str) {
        try {
            return e(zipInputStream, str);
        } finally {
            g6.g.b(zipInputStream);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static o<u5.c> e(ZipInputStream zipInputStream, String str) {
        k kVar;
        HashMap hashMap = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            u5.c cVar = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    x b9 = mt.s.b(mt.s.g(zipInputStream));
                    String[] strArr = f6.c.f13593e;
                    cVar = (u5.c) c(new f6.d(b9), null, false).f32152a;
                } else {
                    if (!name.contains(".png") && !name.contains(".webp")) {
                        zipInputStream.closeEntry();
                    }
                    hashMap.put(name.split("/")[r1.length - 1], BitmapFactory.decodeStream(zipInputStream));
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (cVar == null) {
                return new o<>(new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                String str2 = (String) entry.getKey();
                Iterator<k> it = cVar.f32053d.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        kVar = it.next();
                        if (kVar.f32126c.equals(str2)) {
                            break;
                        }
                    } else {
                        kVar = null;
                        break;
                    }
                }
                if (kVar != null) {
                    Bitmap bitmap = (Bitmap) entry.getValue();
                    PathMeasure pathMeasure = g6.g.f14642a;
                    int width = bitmap.getWidth();
                    int i10 = kVar.f32124a;
                    int i11 = kVar.f32125b;
                    if (width != i10 || bitmap.getHeight() != i11) {
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, true);
                        bitmap.recycle();
                        bitmap = createScaledBitmap;
                    }
                    kVar.f32127d = bitmap;
                }
            }
            for (Map.Entry<String, k> entry2 : cVar.f32053d.entrySet()) {
                if (entry2.getValue().f32127d == null) {
                    return new o<>(new IllegalStateException("There is no image for " + entry2.getValue().f32126c));
                }
            }
            if (str != null) {
                z5.g.f38068b.f38069a.put(str, cVar);
            }
            return new o<>(cVar);
        } catch (IOException e10) {
            return new o<>(e10);
        }
    }

    public static String f(Context context, int i10) {
        boolean z10;
        String str;
        StringBuilder sb2 = new StringBuilder("rawRes");
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            str = "_night_";
        } else {
            str = "_day_";
        }
        sb2.append(str);
        sb2.append(i10);
        return sb2.toString();
    }
}
