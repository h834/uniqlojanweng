package je;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.r;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import je.a;
import ke.f;
import xd.x;
import yb.a3;

/* compiled from: com.google.android.gms:play-services-measurement-api@@22.1.2 */
/* loaded from: classes2.dex */
public final class b implements je.a {

    /* renamed from: c, reason: collision with root package name */
    public static volatile b f18011c;

    /* renamed from: a, reason: collision with root package name */
    public final xb.a f18012a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f18013b;

    /* compiled from: com.google.android.gms:play-services-measurement-api@@22.1.2 */
    /* loaded from: classes2.dex */
    public class a implements a.InterfaceC0258a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f18014a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b f18015b;

        public a(b bVar, String str) {
            this.f18014a = str;
            this.f18015b = bVar;
        }

        @Override // je.a.InterfaceC0258a
        public final void a(Set<String> set) {
            b bVar = this.f18015b;
            String str = this.f18014a;
            if (bVar.i(str) && str.equals("fiam") && set != null && !set.isEmpty()) {
                ((ke.a) bVar.f18013b.get(str)).a(set);
            }
        }
    }

    public b(xb.a aVar) {
        r.j(aVar);
        this.f18012a = aVar;
        this.f18013b = new ConcurrentHashMap();
    }

    @Override // je.a
    public final void a(@NonNull String str, @NonNull String str2) {
        if (!ke.b.d(str2) || !ke.b.b(str2, "_ln")) {
            return;
        }
        this.f18012a.f35245a.zza(str2, "_ln", (Object) str, true);
    }

    @Override // je.a
    @NonNull
    public final Map<String, Object> b(boolean z10) {
        return this.f18012a.f35245a.zza((String) null, (String) null, z10);
    }

    @Override // je.a
    public final void c(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        if (!ke.b.d(str) || !ke.b.a(bundle, str2) || !ke.b.c(str, str2, bundle)) {
            return;
        }
        if ("clx".equals(str) && "_ae".equals(str2)) {
            bundle.putLong("_r", 1L);
        }
        this.f18012a.f35245a.zzb(str, str2, bundle);
    }

    @Override // je.a
    public final int d(@NonNull String str) {
        return this.f18012a.f35245a.zza(str);
    }

    @Override // je.a
    @NonNull
    public final a.InterfaceC0258a e(@NonNull String str, @NonNull a.b bVar) {
        Object obj;
        r.j(bVar);
        if (!ke.b.d(str) || i(str)) {
            return null;
        }
        boolean equals = "fiam".equals(str);
        xb.a aVar = this.f18012a;
        if (equals) {
            obj = new ke.d(aVar, bVar);
        } else if ("clx".equals(str)) {
            obj = new f(aVar, bVar);
        } else {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        this.f18013b.put(str, obj);
        return new a(this, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
    
        if (r2 != null) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    @Override // je.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(@NonNull a.c cVar) {
        boolean z10;
        String str;
        String str2;
        String str3;
        Throwable th2;
        ObjectInputStream objectInputStream;
        ObjectOutputStream objectOutputStream;
        x<String> xVar = ke.b.f20837a;
        String str4 = cVar.f17997a;
        if (str4 != null && !str4.isEmpty()) {
            Object obj = cVar.f17999c;
            if (obj != null) {
                Object obj2 = null;
                try {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                        try {
                            objectOutputStream.writeObject(obj);
                            objectOutputStream.flush();
                            objectInputStream = new ObjectInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
                            try {
                                Object readObject = objectInputStream.readObject();
                                objectOutputStream.close();
                                objectInputStream.close();
                                obj2 = readObject;
                            } catch (Throwable th3) {
                                th2 = th3;
                                if (objectOutputStream != null) {
                                    objectOutputStream.close();
                                }
                                if (objectInputStream != null) {
                                    objectInputStream.close();
                                    throw th2;
                                }
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            objectInputStream = null;
                        }
                    } catch (IOException | ClassNotFoundException unused) {
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    objectInputStream = null;
                    objectOutputStream = null;
                }
            }
            if (ke.b.d(str4) && ke.b.b(str4, cVar.f17998b) && (((str = cVar.f18006k) == null || (ke.b.a(cVar.f18007l, str) && ke.b.c(str4, cVar.f18006k, cVar.f18007l))) && (((str2 = cVar.h) == null || (ke.b.a(cVar.f18004i, str2) && ke.b.c(str4, cVar.h, cVar.f18004i))) && ((str3 = cVar.f18002f) == null || (ke.b.a(cVar.f18003g, str3) && ke.b.c(str4, cVar.f18002f, cVar.f18003g)))))) {
                z10 = true;
                if (z10) {
                    return;
                }
                Bundle bundle = new Bundle();
                String str5 = cVar.f17997a;
                if (str5 != null) {
                    bundle.putString("origin", str5);
                }
                String str6 = cVar.f17998b;
                if (str6 != null) {
                    bundle.putString("name", str6);
                }
                Object obj3 = cVar.f17999c;
                if (obj3 != null) {
                    a3.c(bundle, obj3);
                }
                String str7 = cVar.f18000d;
                if (str7 != null) {
                    bundle.putString("trigger_event_name", str7);
                }
                bundle.putLong("trigger_timeout", cVar.f18001e);
                String str8 = cVar.f18002f;
                if (str8 != null) {
                    bundle.putString("timed_out_event_name", str8);
                }
                Bundle bundle2 = cVar.f18003g;
                if (bundle2 != null) {
                    bundle.putBundle("timed_out_event_params", bundle2);
                }
                String str9 = cVar.h;
                if (str9 != null) {
                    bundle.putString("triggered_event_name", str9);
                }
                Bundle bundle3 = cVar.f18004i;
                if (bundle3 != null) {
                    bundle.putBundle("triggered_event_params", bundle3);
                }
                bundle.putLong("time_to_live", cVar.f18005j);
                String str10 = cVar.f18006k;
                if (str10 != null) {
                    bundle.putString("expired_event_name", str10);
                }
                Bundle bundle4 = cVar.f18007l;
                if (bundle4 != null) {
                    bundle.putBundle("expired_event_params", bundle4);
                }
                bundle.putLong("creation_timestamp", cVar.f18008m);
                bundle.putBoolean("active", cVar.f18009n);
                bundle.putLong("triggered_timestamp", cVar.f18010o);
                this.f18012a.f35245a.zza(bundle);
                return;
            }
        }
        z10 = false;
        if (z10) {
        }
    }

    @Override // je.a
    public final void g(@NonNull String str) {
        this.f18012a.f35245a.zza(str, (String) null, (Bundle) null);
    }

    @Override // je.a
    @NonNull
    public final List h(@NonNull String str) {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : this.f18012a.f35245a.zza(str, "")) {
            x<String> xVar = ke.b.f20837a;
            r.j(bundle);
            a.c cVar = new a.c();
            String str2 = (String) a3.b(bundle, "origin", String.class, null);
            r.j(str2);
            cVar.f17997a = str2;
            String str3 = (String) a3.b(bundle, "name", String.class, null);
            r.j(str3);
            cVar.f17998b = str3;
            cVar.f17999c = a3.b(bundle, "value", Object.class, null);
            cVar.f18000d = (String) a3.b(bundle, "trigger_event_name", String.class, null);
            cVar.f18001e = ((Long) a3.b(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            cVar.f18002f = (String) a3.b(bundle, "timed_out_event_name", String.class, null);
            cVar.f18003g = (Bundle) a3.b(bundle, "timed_out_event_params", Bundle.class, null);
            cVar.h = (String) a3.b(bundle, "triggered_event_name", String.class, null);
            cVar.f18004i = (Bundle) a3.b(bundle, "triggered_event_params", Bundle.class, null);
            cVar.f18005j = ((Long) a3.b(bundle, "time_to_live", Long.class, 0L)).longValue();
            cVar.f18006k = (String) a3.b(bundle, "expired_event_name", String.class, null);
            cVar.f18007l = (Bundle) a3.b(bundle, "expired_event_params", Bundle.class, null);
            cVar.f18009n = ((Boolean) a3.b(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            cVar.f18008m = ((Long) a3.b(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            cVar.f18010o = ((Long) a3.b(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
            arrayList.add(cVar);
        }
        return arrayList;
    }

    public final boolean i(@NonNull String str) {
        if (!str.isEmpty()) {
            ConcurrentHashMap concurrentHashMap = this.f18013b;
            if (concurrentHashMap.containsKey(str) && concurrentHashMap.get(str) != null) {
                return true;
            }
            return false;
        }
        return false;
    }
}
