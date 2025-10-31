package com.bumptech.glide;

import a7.l;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import c7.a;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.google.android.gms.common.api.a;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import l6.k;
import l6.m;
import n6.m;
import p6.i;
import q6.a;
import r6.a;
import r6.b;
import r6.d;
import r6.e;
import r6.f;
import r6.k;
import r6.t;
import r6.u;
import r6.v;
import r6.w;
import r6.x;
import r6.y;
import s6.a;
import s6.b;
import s6.c;
import s6.d;
import s6.e;
import s6.f;
import u6.n;
import u6.s;
import u6.v;
import u6.x;
import u6.y;
import v6.a;

/* compiled from: Glide.java */
/* loaded from: classes.dex */
public final class c implements ComponentCallbacks2 {

    /* renamed from: q, reason: collision with root package name */
    public static volatile c f7862q;

    /* renamed from: r, reason: collision with root package name */
    public static volatile boolean f7863r;

    /* renamed from: a, reason: collision with root package name */
    public final o6.d f7864a;

    /* renamed from: b, reason: collision with root package name */
    public final p6.h f7865b;

    /* renamed from: c, reason: collision with root package name */
    public final f f7866c;

    /* renamed from: d, reason: collision with root package name */
    public final Registry f7867d;

    /* renamed from: e, reason: collision with root package name */
    public final o6.b f7868e;

    /* renamed from: f, reason: collision with root package name */
    public final l f7869f;

    /* renamed from: i, reason: collision with root package name */
    public final a7.d f7870i;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f7871p = new ArrayList();

    /* compiled from: Glide.java */
    /* loaded from: classes.dex */
    public interface a {
        @NonNull
        d7.e build();
    }

    public c(@NonNull Context context, @NonNull m mVar, @NonNull p6.h hVar, @NonNull o6.d dVar, @NonNull o6.b bVar, @NonNull l lVar, @NonNull a7.d dVar2, int i10, @NonNull a aVar, @NonNull w.b bVar2, @NonNull List list) {
        g gVar = g.LOW;
        this.f7864a = dVar;
        this.f7868e = bVar;
        this.f7865b = hVar;
        this.f7869f = lVar;
        this.f7870i = dVar2;
        Resources resources = context.getResources();
        Registry registry = new Registry();
        this.f7867d = registry;
        DefaultImageHeaderParser defaultImageHeaderParser = new DefaultImageHeaderParser();
        c7.b bVar3 = registry.f7859g;
        synchronized (bVar3) {
            bVar3.f7209a.add(defaultImageHeaderParser);
        }
        int i11 = Build.VERSION.SDK_INT;
        n nVar = new n();
        c7.b bVar4 = registry.f7859g;
        synchronized (bVar4) {
            bVar4.f7209a.add(nVar);
        }
        ArrayList d5 = registry.d();
        y6.a aVar2 = new y6.a(context, d5, dVar, bVar);
        y yVar = new y(dVar, new y.g());
        u6.k kVar = new u6.k(registry.d(), resources.getDisplayMetrics(), dVar, bVar);
        u6.f fVar = new u6.f(kVar);
        v vVar = new v(kVar, bVar);
        w6.e eVar = new w6.e(context);
        t.c cVar = new t.c(resources);
        t.d dVar3 = new t.d(resources);
        t.b bVar5 = new t.b(resources);
        t.a aVar3 = new t.a(resources);
        u6.c cVar2 = new u6.c(bVar);
        z6.a aVar4 = new z6.a();
        z6.d dVar4 = new z6.d();
        ContentResolver contentResolver = context.getContentResolver();
        r6.c cVar3 = new r6.c();
        c7.a aVar5 = registry.f7854b;
        synchronized (aVar5) {
            aVar5.f7206a.add(new a.C0082a(ByteBuffer.class, cVar3));
        }
        u uVar = new u(bVar);
        c7.a aVar6 = registry.f7854b;
        synchronized (aVar6) {
            aVar6.f7206a.add(new a.C0082a(InputStream.class, uVar));
        }
        registry.c(fVar, ByteBuffer.class, Bitmap.class, "Bitmap");
        registry.c(vVar, InputStream.class, Bitmap.class, "Bitmap");
        registry.c(new s(kVar), ParcelFileDescriptor.class, Bitmap.class, "Bitmap");
        registry.c(yVar, ParcelFileDescriptor.class, Bitmap.class, "Bitmap");
        registry.c(new y(dVar, new y.c()), AssetFileDescriptor.class, Bitmap.class, "Bitmap");
        w.a<?> aVar7 = w.a.f29113a;
        registry.a(Bitmap.class, Bitmap.class, aVar7);
        registry.c(new x(), Bitmap.class, Bitmap.class, "Bitmap");
        registry.b(Bitmap.class, cVar2);
        registry.c(new u6.a(resources, fVar), ByteBuffer.class, BitmapDrawable.class, "BitmapDrawable");
        registry.c(new u6.a(resources, vVar), InputStream.class, BitmapDrawable.class, "BitmapDrawable");
        registry.c(new u6.a(resources, yVar), ParcelFileDescriptor.class, BitmapDrawable.class, "BitmapDrawable");
        registry.b(BitmapDrawable.class, new u6.b(dVar, cVar2));
        registry.c(new y6.j(d5, aVar2, bVar), InputStream.class, y6.c.class, "Gif");
        registry.c(aVar2, ByteBuffer.class, y6.c.class, "Gif");
        registry.b(y6.c.class, new y6.d());
        registry.a(j6.a.class, j6.a.class, aVar7);
        registry.c(new y6.h(dVar), j6.a.class, Bitmap.class, "Bitmap");
        registry.c(eVar, Uri.class, Drawable.class, "legacy_append");
        registry.c(new u6.u(eVar, dVar), Uri.class, Bitmap.class, "legacy_append");
        registry.g(new a.C0470a());
        registry.a(File.class, ByteBuffer.class, new d.b());
        registry.a(File.class, InputStream.class, new f.e());
        registry.c(new x6.a(), File.class, File.class, "legacy_append");
        registry.a(File.class, ParcelFileDescriptor.class, new f.b());
        registry.a(File.class, File.class, aVar7);
        registry.g(new k.a(bVar));
        registry.g(new m.a());
        Class cls = Integer.TYPE;
        registry.a(cls, InputStream.class, cVar);
        registry.a(cls, ParcelFileDescriptor.class, bVar5);
        registry.a(Integer.class, InputStream.class, cVar);
        registry.a(Integer.class, ParcelFileDescriptor.class, bVar5);
        registry.a(Integer.class, Uri.class, dVar3);
        registry.a(cls, AssetFileDescriptor.class, aVar3);
        registry.a(Integer.class, AssetFileDescriptor.class, aVar3);
        registry.a(cls, Uri.class, dVar3);
        registry.a(String.class, InputStream.class, new e.c());
        registry.a(Uri.class, InputStream.class, new e.c());
        registry.a(String.class, InputStream.class, new v.c());
        registry.a(String.class, ParcelFileDescriptor.class, new v.b());
        registry.a(String.class, AssetFileDescriptor.class, new v.a());
        registry.a(Uri.class, InputStream.class, new b.a());
        registry.a(Uri.class, InputStream.class, new a.c(context.getAssets()));
        registry.a(Uri.class, ParcelFileDescriptor.class, new a.b(context.getAssets()));
        registry.a(Uri.class, InputStream.class, new c.a(context));
        registry.a(Uri.class, InputStream.class, new d.a(context));
        if (i11 >= 29) {
            registry.a(Uri.class, InputStream.class, new e.c(context));
            registry.a(Uri.class, ParcelFileDescriptor.class, new e.b(context));
        }
        registry.a(Uri.class, InputStream.class, new x.d(contentResolver));
        registry.a(Uri.class, ParcelFileDescriptor.class, new x.b(contentResolver));
        registry.a(Uri.class, AssetFileDescriptor.class, new x.a(contentResolver));
        registry.a(Uri.class, InputStream.class, new y.a());
        registry.a(URL.class, InputStream.class, new f.a());
        registry.a(Uri.class, File.class, new k.a(context));
        registry.a(r6.g.class, InputStream.class, new a.C0426a());
        registry.a(byte[].class, ByteBuffer.class, new b.a());
        registry.a(byte[].class, InputStream.class, new b.d());
        registry.a(Uri.class, Uri.class, aVar7);
        registry.a(Drawable.class, Drawable.class, aVar7);
        registry.c(new w6.f(), Drawable.class, Drawable.class, "legacy_append");
        registry.f(Bitmap.class, BitmapDrawable.class, new z6.b(resources));
        registry.f(Bitmap.class, byte[].class, aVar4);
        registry.f(Drawable.class, byte[].class, new z6.c(dVar, aVar4, dVar4));
        registry.f(y6.c.class, byte[].class, dVar4);
        u6.y yVar2 = new u6.y(dVar, new y.d());
        registry.c(yVar2, ByteBuffer.class, Bitmap.class, "legacy_append");
        registry.c(new u6.a(resources, yVar2), ByteBuffer.class, BitmapDrawable.class, "legacy_append");
        this.f7866c = new f(context, bVar, registry, new a7.g(), aVar, bVar2, list, mVar, i10);
    }

    public static void a(@NonNull Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        l.b bVar;
        int i10;
        if (!f7863r) {
            f7863r = true;
            d dVar = new d();
            Context applicationContext = context.getApplicationContext();
            Collections.emptyList();
            if (generatedAppGlideModule != null) {
                generatedAppGlideModule.c();
            }
            if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Loading Glide modules");
            }
            ArrayList<b7.c> arrayList = new ArrayList();
            try {
                ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
                if (applicationInfo.metaData == null) {
                    if (Log.isLoggable("ManifestParser", 3)) {
                        Log.d("ManifestParser", "Got null app info metadata");
                    }
                } else {
                    if (Log.isLoggable("ManifestParser", 2)) {
                        Log.v("ManifestParser", "Got app info metadata: " + applicationInfo.metaData);
                    }
                    for (String str : applicationInfo.metaData.keySet()) {
                        if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                            arrayList.add(b7.e.a(str));
                            if (Log.isLoggable("ManifestParser", 3)) {
                                Log.d("ManifestParser", "Loaded Glide module: " + str);
                            }
                        }
                    }
                    if (Log.isLoggable("ManifestParser", 3)) {
                        Log.d("ManifestParser", "Finished loading Glide modules");
                    }
                }
                if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
                    Set<Class<?>> d5 = generatedAppGlideModule.d();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        b7.c cVar = (b7.c) it.next();
                        if (d5.contains(cVar.getClass())) {
                            if (Log.isLoggable("Glide", 3)) {
                                Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + cVar);
                            }
                            it.remove();
                        }
                    }
                }
                if (Log.isLoggable("Glide", 3)) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Log.d("Glide", "Discovered GlideModule from manifest: " + ((b7.c) it2.next()).getClass());
                    }
                }
                if (generatedAppGlideModule != null) {
                    bVar = generatedAppGlideModule.e();
                } else {
                    bVar = null;
                }
                dVar.f7883m = bVar;
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    ((b7.c) it3.next()).a(applicationContext, dVar);
                }
                if (generatedAppGlideModule != null) {
                    generatedAppGlideModule.a(applicationContext, dVar);
                }
                if (dVar.f7877f == null) {
                    if (q6.a.f28160c == 0) {
                        q6.a.f28160c = Math.min(4, Runtime.getRuntime().availableProcessors());
                    }
                    int i11 = q6.a.f28160c;
                    if (!TextUtils.isEmpty("source")) {
                        dVar.f7877f = new q6.a(new ThreadPoolExecutor(i11, i11, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new a.ThreadFactoryC0381a("source", false)));
                    } else {
                        throw new IllegalArgumentException("Name must be non-null and non-empty, but given: source");
                    }
                }
                if (dVar.f7878g == null) {
                    int i12 = q6.a.f28160c;
                    if (!TextUtils.isEmpty("disk-cache")) {
                        dVar.f7878g = new q6.a(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new a.ThreadFactoryC0381a("disk-cache", true)));
                    } else {
                        throw new IllegalArgumentException("Name must be non-null and non-empty, but given: disk-cache");
                    }
                }
                if (dVar.f7884n == null) {
                    if (q6.a.f28160c == 0) {
                        q6.a.f28160c = Math.min(4, Runtime.getRuntime().availableProcessors());
                    }
                    if (q6.a.f28160c >= 4) {
                        i10 = 2;
                    } else {
                        i10 = 1;
                    }
                    if (!TextUtils.isEmpty("animation")) {
                        dVar.f7884n = new q6.a(new ThreadPoolExecutor(i10, i10, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new a.ThreadFactoryC0381a("animation", true)));
                    } else {
                        throw new IllegalArgumentException("Name must be non-null and non-empty, but given: animation");
                    }
                }
                if (dVar.f7879i == null) {
                    dVar.f7879i = new p6.i(new i.a(applicationContext));
                }
                if (dVar.f7880j == null) {
                    dVar.f7880j = new a7.f();
                }
                if (dVar.f7874c == null) {
                    int i13 = dVar.f7879i.f27128a;
                    if (i13 > 0) {
                        dVar.f7874c = new o6.j(i13);
                    } else {
                        dVar.f7874c = new o6.e();
                    }
                }
                if (dVar.f7875d == null) {
                    dVar.f7875d = new o6.i(dVar.f7879i.f27130c);
                }
                if (dVar.f7876e == null) {
                    dVar.f7876e = new p6.g(dVar.f7879i.f27129b);
                }
                if (dVar.h == null) {
                    dVar.h = new p6.f(applicationContext);
                }
                if (dVar.f7873b == null) {
                    dVar.f7873b = new n6.m(dVar.f7876e, dVar.h, dVar.f7878g, dVar.f7877f, new q6.a(new ThreadPoolExecutor(0, a.e.API_PRIORITY_OTHER, q6.a.f28159b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new a.ThreadFactoryC0381a("source-unlimited", false))), dVar.f7884n);
                }
                List<d7.d<Object>> list = dVar.f7885o;
                if (list == null) {
                    dVar.f7885o = Collections.emptyList();
                } else {
                    dVar.f7885o = Collections.unmodifiableList(list);
                }
                c cVar2 = new c(applicationContext, dVar.f7873b, dVar.f7876e, dVar.f7874c, dVar.f7875d, new l(dVar.f7883m), dVar.f7880j, dVar.f7881k, dVar.f7882l, dVar.f7872a, dVar.f7885o);
                for (b7.c cVar3 : arrayList) {
                    try {
                        cVar3.b();
                    } catch (AbstractMethodError e10) {
                        throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ".concat(cVar3.getClass().getName()), e10);
                    }
                }
                if (generatedAppGlideModule != null) {
                    generatedAppGlideModule.b();
                }
                applicationContext.registerComponentCallbacks(cVar2);
                f7862q = cVar2;
                f7863r = false;
                return;
            } catch (PackageManager.NameNotFoundException e11) {
                throw new RuntimeException("Unable to find metadata to parse GlideModules", e11);
            }
        }
        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
    }

    @NonNull
    public static c b(@NonNull Context context) {
        GeneratedAppGlideModule generatedAppGlideModule;
        if (f7862q == null) {
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
                generatedAppGlideModule = null;
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e10);
            } catch (InstantiationException e11) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e11);
            } catch (NoSuchMethodException e12) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e12);
            } catch (InvocationTargetException e13) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e13);
            }
            synchronized (c.class) {
                if (f7862q == null) {
                    a(context, generatedAppGlideModule);
                }
            }
        }
        return f7862q;
    }

    @NonNull
    public static l c(Context context) {
        if (context != null) {
            return b(context).f7869f;
        }
        throw new NullPointerException("You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
    }

    public final void d(j jVar) {
        synchronized (this.f7871p) {
            if (this.f7871p.contains(jVar)) {
                this.f7871p.remove(jVar);
            } else {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        boolean z10;
        char[] cArr = h7.k.f15616a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            ((h7.g) this.f7865b).d(0L);
            this.f7864a.b();
            this.f7868e.b();
            return;
        }
        throw new IllegalArgumentException("You must call this method on the main thread");
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        boolean z10;
        long j10;
        char[] cArr = h7.k.f15616a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            Iterator it = this.f7871p.iterator();
            while (it.hasNext()) {
                ((j) it.next()).getClass();
            }
            p6.g gVar = (p6.g) this.f7865b;
            gVar.getClass();
            if (i10 >= 40) {
                gVar.d(0L);
            } else if (i10 >= 20 || i10 == 15) {
                synchronized (gVar) {
                    j10 = gVar.f15610b;
                }
                gVar.d(j10 / 2);
            }
            this.f7864a.a(i10);
            this.f7868e.a(i10);
            return;
        }
        throw new IllegalArgumentException("You must call this method on the main thread");
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
