package com.google.android.gms.dynamite;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.common.zzc;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import qb.e;
import qb.f;
import qb.g;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class DynamiteModule {

    /* renamed from: d, reason: collision with root package name */
    public static Boolean f8813d = null;

    /* renamed from: e, reason: collision with root package name */
    public static String f8814e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f8815f = false;

    /* renamed from: g, reason: collision with root package name */
    public static int f8816g = -1;
    public static Boolean h;

    /* renamed from: l, reason: collision with root package name */
    public static f f8820l;

    /* renamed from: m, reason: collision with root package name */
    public static g f8821m;

    /* renamed from: a, reason: collision with root package name */
    public final Context f8822a;

    /* renamed from: i, reason: collision with root package name */
    public static final ThreadLocal f8817i = new ThreadLocal();

    /* renamed from: j, reason: collision with root package name */
    public static final qb.d f8818j = new qb.d();

    /* renamed from: k, reason: collision with root package name */
    public static final com.google.android.gms.dynamite.a f8819k = new com.google.android.gms.dynamite.a();

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public static final b f8811b = new b();

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public static final c f8812c = new c();

    /* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    @DynamiteApi
    /* loaded from: classes.dex */
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    /* loaded from: classes.dex */
    public static class LoadingException extends Exception {
        public /* synthetic */ LoadingException(String str) {
            super(str);
        }

        public /* synthetic */ LoadingException(String str, Throwable th2) {
            super(str, th2);
        }
    }

    /* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    /* loaded from: classes.dex */
    public interface a {

        /* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
        /* renamed from: com.google.android.gms.dynamite.DynamiteModule$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public interface InterfaceC0108a {
            int a(@NonNull Context context, @NonNull String str, boolean z10);

            int b(@NonNull Context context, @NonNull String str);
        }

        /* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
        /* loaded from: classes.dex */
        public static class b {

            /* renamed from: a, reason: collision with root package name */
            public int f8823a = 0;

            /* renamed from: b, reason: collision with root package name */
            public int f8824b = 0;

            /* renamed from: c, reason: collision with root package name */
            public int f8825c = 0;
        }

        @NonNull
        b a(@NonNull Context context, @NonNull String str, @NonNull InterfaceC0108a interfaceC0108a);
    }

    public DynamiteModule(Context context) {
        this.f8822a = context;
    }

    public static int a(@NonNull Context context, @NonNull String str) {
        try {
            Class<?> loadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (!p.a(declaredField.get(null), str)) {
                Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
                return 0;
            }
            return declaredField2.getInt(null);
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e10) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e10.getMessage())));
            return 0;
        }
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public static DynamiteModule c(@NonNull Context context, @NonNull a aVar, @NonNull String str) {
        DynamiteModule dynamiteModule;
        Boolean bool;
        pb.a b9;
        DynamiteModule dynamiteModule2;
        g gVar;
        boolean z10;
        Boolean valueOf;
        pb.a b10;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            ThreadLocal threadLocal = f8817i;
            e eVar = (e) threadLocal.get();
            e eVar2 = new e(0);
            threadLocal.set(eVar2);
            qb.d dVar = f8818j;
            long longValue = ((Long) dVar.get()).longValue();
            try {
                dVar.set(Long.valueOf(SystemClock.elapsedRealtime()));
                a.b a10 = aVar.a(context, str, f8819k);
                try {
                    Log.i("DynamiteModule", "Considering local module " + str + ":" + a10.f8823a + " and remote module " + str + ":" + a10.f8824b);
                    int i10 = a10.f8825c;
                    if (i10 != 0) {
                        if (i10 == -1) {
                            if (a10.f8823a != 0) {
                                i10 = -1;
                            }
                        }
                        if (i10 != 1 || a10.f8824b != 0) {
                            if (i10 == -1) {
                                Log.i("DynamiteModule", "Selected local version of ".concat(str));
                                dynamiteModule = new DynamiteModule(applicationContext);
                            } else if (i10 == 1) {
                                try {
                                    int i11 = a10.f8824b;
                                    try {
                                        synchronized (DynamiteModule.class) {
                                            if (g(context)) {
                                                bool = f8813d;
                                            } else {
                                                throw new LoadingException("Remote loading disabled");
                                            }
                                        }
                                        if (bool != null) {
                                            if (bool.booleanValue()) {
                                                Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i11);
                                                synchronized (DynamiteModule.class) {
                                                    gVar = f8821m;
                                                }
                                                if (gVar != null) {
                                                    e eVar3 = (e) threadLocal.get();
                                                    if (eVar3 != null && eVar3.f28326a != null) {
                                                        Context applicationContext2 = context.getApplicationContext();
                                                        Cursor cursor = eVar3.f28326a;
                                                        new pb.b(null);
                                                        synchronized (DynamiteModule.class) {
                                                            if (f8816g >= 2) {
                                                                z10 = true;
                                                            } else {
                                                                z10 = false;
                                                            }
                                                            valueOf = Boolean.valueOf(z10);
                                                        }
                                                        if (valueOf.booleanValue()) {
                                                            Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                            b10 = gVar.c(new pb.b(applicationContext2), str, i11, new pb.b(cursor));
                                                        } else {
                                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                            b10 = gVar.b(new pb.b(applicationContext2), str, i11, new pb.b(cursor));
                                                        }
                                                        Context context2 = (Context) pb.b.c(b10);
                                                        if (context2 != null) {
                                                            dynamiteModule2 = new DynamiteModule(context2);
                                                        } else {
                                                            throw new LoadingException("Failed to get module context");
                                                        }
                                                    } else {
                                                        throw new LoadingException("No result cursor");
                                                    }
                                                } else {
                                                    throw new LoadingException("DynamiteLoaderV2 was not cached.");
                                                }
                                            } else {
                                                Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i11);
                                                f h10 = h(context);
                                                if (h10 != null) {
                                                    Parcel zzB = h10.zzB(6, h10.zza());
                                                    int readInt = zzB.readInt();
                                                    zzB.recycle();
                                                    if (readInt >= 3) {
                                                        e eVar4 = (e) threadLocal.get();
                                                        if (eVar4 != null) {
                                                            b9 = h10.c(new pb.b(context), str, i11, new pb.b(eVar4.f28326a));
                                                        } else {
                                                            throw new LoadingException("No cached result cursor holder");
                                                        }
                                                    } else if (readInt == 2) {
                                                        Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                        b9 = h10.H(new pb.b(context), str, i11);
                                                    } else {
                                                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                        b9 = h10.b(new pb.b(context), str, i11);
                                                    }
                                                    Object c10 = pb.b.c(b9);
                                                    if (c10 != null) {
                                                        dynamiteModule2 = new DynamiteModule((Context) c10);
                                                    } else {
                                                        throw new LoadingException("Failed to load remote module.");
                                                    }
                                                } else {
                                                    throw new LoadingException("Failed to create IDynamiteLoader.");
                                                }
                                            }
                                            dynamiteModule = dynamiteModule2;
                                        } else {
                                            throw new LoadingException("Failed to determine which loading route to use.");
                                        }
                                    } catch (RemoteException e10) {
                                        throw new LoadingException("Failed to load remote module.", e10);
                                    } catch (LoadingException e11) {
                                        throw e11;
                                    } catch (Throwable th2) {
                                        throw new LoadingException("Failed to load remote module.", th2);
                                    }
                                } catch (LoadingException e12) {
                                    Log.w("DynamiteModule", "Failed to load remote module: " + e12.getMessage());
                                    int i12 = a10.f8823a;
                                    if (i12 != 0 && aVar.a(context, str, new d(i12)).f8825c == -1) {
                                        Log.i("DynamiteModule", "Selected local version of ".concat(str));
                                        dynamiteModule = new DynamiteModule(applicationContext);
                                    } else {
                                        throw new LoadingException("Remote load failed. No local fallback found.", e12);
                                    }
                                }
                            } else {
                                throw new LoadingException("VersionPolicy returned invalid code:" + i10);
                            }
                            if (longValue == 0) {
                                f8818j.remove();
                            } else {
                                f8818j.set(Long.valueOf(longValue));
                            }
                            Cursor cursor2 = eVar2.f28326a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            f8817i.set(eVar);
                            return dynamiteModule;
                        }
                    }
                    throw new LoadingException("No acceptable module " + str + " found. Local version is " + a10.f8823a + " and remote version is " + a10.f8824b + ".");
                } catch (Throwable th3) {
                    th = th3;
                    eVar = eVar;
                    if (longValue == 0) {
                        f8818j.remove();
                    } else {
                        f8818j.set(Long.valueOf(longValue));
                    }
                    Cursor cursor3 = eVar2.f28326a;
                    if (cursor3 != null) {
                        cursor3.close();
                    }
                    f8817i.set(eVar);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            throw new LoadingException("null application Context");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x016e, code lost:
    
        if (r2 != false) goto L96;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int d(@NonNull Context context, @NonNull String str, boolean z10) {
        Field declaredField;
        Throwable th2;
        Cursor cursor;
        RemoteException e10;
        int readInt;
        Cursor cursor2;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f8813d;
                boolean z11 = true;
                Cursor cursor3 = null;
                if (bool == null) {
                    try {
                        declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e11) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e11.toString());
                        bool = Boolean.FALSE;
                    }
                    synchronized (declaredField.getDeclaringClass()) {
                        ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                        if (classLoader == ClassLoader.getSystemClassLoader()) {
                            bool = Boolean.FALSE;
                        } else if (classLoader != null) {
                            try {
                                f(classLoader);
                            } catch (LoadingException unused) {
                            }
                            bool = Boolean.TRUE;
                        } else {
                            if (!g(context)) {
                                return 0;
                            }
                            if (!f8815f) {
                                Boolean bool2 = Boolean.TRUE;
                                if (!bool2.equals(null)) {
                                    try {
                                        int e12 = e(context, str, z10, true);
                                        String str2 = f8814e;
                                        if (str2 != null && !str2.isEmpty()) {
                                            ClassLoader a10 = qb.b.a();
                                            if (a10 == null) {
                                                if (Build.VERSION.SDK_INT >= 29) {
                                                    String str3 = f8814e;
                                                    r.j(str3);
                                                    a10 = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                } else {
                                                    String str4 = f8814e;
                                                    r.j(str4);
                                                    a10 = new qb.c(ClassLoader.getSystemClassLoader(), str4);
                                                }
                                            }
                                            f(a10);
                                            declaredField.set(null, a10);
                                            f8813d = bool2;
                                            return e12;
                                        }
                                        return e12;
                                    } catch (LoadingException unused2) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                            bool = Boolean.FALSE;
                        }
                        f8813d = bool;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return e(context, str, z10, false);
                    } catch (LoadingException e13) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e13.getMessage());
                        return 0;
                    }
                }
                f h10 = h(context);
                try {
                    if (h10 == null) {
                        return 0;
                    }
                    try {
                        Parcel zzB = h10.zzB(6, h10.zza());
                        int readInt2 = zzB.readInt();
                        zzB.recycle();
                        if (readInt2 >= 3) {
                            ThreadLocal threadLocal = f8817i;
                            e eVar = (e) threadLocal.get();
                            if (eVar != null && (cursor2 = eVar.f28326a) != null) {
                                return cursor2.getInt(0);
                            }
                            cursor = (Cursor) pb.b.c(h10.Z(new pb.b(context), str, z10, ((Long) f8818j.get()).longValue()));
                            if (cursor != null) {
                                try {
                                    if (cursor.moveToFirst()) {
                                        readInt = cursor.getInt(0);
                                        if (readInt > 0) {
                                            e eVar2 = (e) threadLocal.get();
                                            if (eVar2 != null && eVar2.f28326a == null) {
                                                eVar2.f28326a = cursor;
                                            } else {
                                                z11 = false;
                                            }
                                        }
                                        cursor3 = cursor;
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    }
                                } catch (RemoteException e14) {
                                    e10 = e14;
                                    cursor3 = cursor;
                                    Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e10.getMessage());
                                    if (cursor3 == null) {
                                        return 0;
                                    }
                                    cursor3.close();
                                    return 0;
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    throw th2;
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            if (cursor == null) {
                                return 0;
                            }
                            cursor.close();
                            return 0;
                        }
                        if (readInt2 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            pb.b bVar = new pb.b(context);
                            Parcel zza = h10.zza();
                            zzc.zze(zza, bVar);
                            zza.writeString(str);
                            zza.writeInt(z10 ? 1 : 0);
                            Parcel zzB2 = h10.zzB(5, zza);
                            readInt = zzB2.readInt();
                            zzB2.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            pb.b bVar2 = new pb.b(context);
                            Parcel zza2 = h10.zza();
                            zzc.zze(zza2, bVar2);
                            zza2.writeString(str);
                            zza2.writeInt(z10 ? 1 : 0);
                            Parcel zzB3 = h10.zzB(3, zza2);
                            readInt = zzB3.readInt();
                            zzB3.recycle();
                        }
                        return readInt;
                    } catch (RemoteException e15) {
                        e10 = e15;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    cursor = null;
                }
            }
        } catch (Throwable th5) {
            try {
                r.j(context);
            } catch (Exception e16) {
                Log.e("CrashUtils", "Error adding exception to DropBox!", e16);
            }
            throw th5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4 A[Catch: all -> 0x00f0, TryCatch #0 {all -> 0x00f0, blocks: (B:41:0x00a6, B:42:0x00ad, B:45:0x00cf, B:47:0x00d4, B:48:0x00d5, B:49:0x00ef), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d5 A[Catch: all -> 0x00f0, TryCatch #0 {all -> 0x00f0, blocks: (B:41:0x00a6, B:42:0x00ad, B:45:0x00cf, B:47:0x00d4, B:48:0x00d5, B:49:0x00ef), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int e(Context context, String str, boolean z10, boolean z11) {
        Exception e10;
        boolean z12;
        Cursor cursor = null;
        try {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                long longValue = ((Long) f8818j.get()).longValue();
                String str2 = "api_force_staging";
                boolean z13 = true;
                if (true != z10) {
                    str2 = "api";
                }
                Cursor query = contentResolver.query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(str2).appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(longValue)).build(), null, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            boolean z14 = false;
                            int i10 = query.getInt(0);
                            if (i10 > 0) {
                                synchronized (DynamiteModule.class) {
                                    f8814e = query.getString(2);
                                    int columnIndex = query.getColumnIndex("loaderVersion");
                                    if (columnIndex >= 0) {
                                        f8816g = query.getInt(columnIndex);
                                    }
                                    int columnIndex2 = query.getColumnIndex("disableStandaloneDynamiteLoader2");
                                    if (columnIndex2 >= 0) {
                                        if (query.getInt(columnIndex2) != 0) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                        f8815f = z12;
                                    } else {
                                        z12 = false;
                                    }
                                }
                                e eVar = (e) f8817i.get();
                                if (eVar != null && eVar.f28326a == null) {
                                    eVar.f28326a = query;
                                } else {
                                    z13 = false;
                                }
                                if (!z13) {
                                    cursor = query;
                                }
                                z14 = z12;
                            } else {
                                cursor = query;
                            }
                            if (z11 && z14) {
                                try {
                                    throw new LoadingException("forcing fallback to container DynamiteLoader impl");
                                } catch (Exception e11) {
                                    e10 = e11;
                                    if (!(e10 instanceof LoadingException)) {
                                        throw e10;
                                    }
                                    throw new LoadingException("V2 version check failed: " + e10.getMessage(), e10);
                                }
                            }
                            if (cursor != null) {
                                cursor.close();
                            }
                            return i10;
                        }
                    } catch (Exception e12) {
                        e10 = e12;
                        if (!(e10 instanceof LoadingException)) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = query;
                        th = th;
                        if (cursor != null) {
                        }
                        throw th;
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new LoadingException("Failed to connect to dynamite module ContentResolver.");
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e13) {
            e10 = e13;
        } catch (Throwable th4) {
            th = th4;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public static void f(ClassLoader classLoader) {
        g gVar;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                gVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                if (queryLocalInterface instanceof g) {
                    gVar = (g) queryLocalInterface;
                } else {
                    gVar = new g(iBinder);
                }
            }
            f8821m = gVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            throw new LoadingException("Failed to instantiate dynamite loader", e10);
        }
    }

    public static boolean g(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(h)) {
            return true;
        }
        boolean z10 = false;
        if (h == null) {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (fb.f.f13690b.c(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z10 = true;
            }
            Boolean valueOf = Boolean.valueOf(z10);
            h = valueOf;
            z10 = valueOf.booleanValue();
            if (z10 && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f8815f = true;
            }
        }
        if (!z10) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z10;
    }

    public static f h(Context context) {
        f fVar;
        synchronized (DynamiteModule.class) {
            f fVar2 = f8820l;
            if (fVar2 != null) {
                return fVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    fVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    if (queryLocalInterface instanceof f) {
                        fVar = (f) queryLocalInterface;
                    } else {
                        fVar = new f(iBinder);
                    }
                }
                if (fVar != null) {
                    f8820l = fVar;
                    return fVar;
                }
            } catch (Exception e10) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e10.getMessage());
            }
            return null;
        }
    }

    @NonNull
    public final IBinder b(@NonNull String str) {
        try {
            return (IBinder) this.f8822a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e10) {
            throw new LoadingException("Failed to instantiate module class: ".concat(str), e10);
        }
    }
}
