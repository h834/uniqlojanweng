package a2;

import af.r;
import af.w;
import af.x;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.JsonReader;
import android.util.Log;
import androidx.media3.common.a;
import androidx.media3.common.d;
import androidx.media3.common.k;
import androidx.media3.common.p;
import androidx.media3.common.q;
import androidx.media3.common.u;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import bf.a;
import com.google.android.gms.tasks.OnFailureListener;
import d2.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import la.p;
import okhttp3.logging.HttpLoggingInterceptor;
import w2.h;
import xd.n0;
import xd.t;
import zg.f;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements d.a, d2.e, MediaCodecUtil.e, p.a, f.a, OnFailureListener, a.InterfaceC0075a, fq.c, j.a, HttpLoggingInterceptor.Logger {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f143a;

    public /* synthetic */ c(int i10) {
        this.f143a = i10;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.e
    public int a(Object obj) {
        Pattern pattern = MediaCodecUtil.f4842a;
        return ((androidx.media3.exoplayer.mediacodec.d) obj).f4863a.startsWith("OMX.google") ? 1 : 0;
    }

    @Override // d2.e
    public void accept(Object obj) {
        ((b.a) obj).c();
    }

    @Override // la.p.a, fq.c, ba.g
    public Object apply(Object obj) {
        boolean z10 = false;
        switch (this.f143a) {
            case 11:
                Cursor cursor = (Cursor) obj;
                ba.c cVar = la.p.f22380f;
                if (cursor.moveToNext()) {
                    return Long.valueOf(cursor.getLong(0));
                }
                return 0L;
            case 12:
                ba.c cVar2 = la.p.f22380f;
                if (((Cursor) obj).getCount() > 0) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 13:
                Cursor cursor2 = (Cursor) obj;
                ba.c cVar3 = la.p.f22380f;
                ArrayList arrayList = new ArrayList();
                int i10 = 0;
                while (cursor2.moveToNext()) {
                    byte[] blob = cursor2.getBlob(0);
                    arrayList.add(blob);
                    i10 += blob.length;
                }
                byte[] bArr = new byte[i10];
                int i11 = 0;
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    byte[] bArr2 = (byte[]) arrayList.get(i12);
                    System.arraycopy(bArr2, 0, bArr, i11, bArr2.length);
                    i11 += bArr2.length;
                }
                return bArr;
            default:
                return ((rh.b) obj).H();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x014f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x005d A[SYNTHETIC] */
    @Override // bf.a.InterfaceC0075a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(JsonReader jsonReader) {
        String str = null;
        byte b9 = 0;
        switch (this.f143a) {
            case 16:
                lf.d dVar = bf.a.f6728a;
                w.a aVar = new w.a();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String nextName = jsonReader.nextName();
                    nextName.getClass();
                    nextName.hashCode();
                    char c10 = 65535;
                    switch (nextName.hashCode()) {
                        case -1536268810:
                            if (nextName.equals("parameterKey")) {
                                c10 = 0;
                            }
                            switch (c10) {
                                case 0:
                                    String nextString = jsonReader.nextString();
                                    if (nextString != null) {
                                        aVar.f819b = nextString;
                                        break;
                                    } else {
                                        throw new NullPointerException("Null parameterKey");
                                    }
                                case 1:
                                    aVar.f821d = jsonReader.nextLong();
                                    aVar.f822e = (byte) (aVar.f822e | 1);
                                    break;
                                case 2:
                                    jsonReader.beginObject();
                                    String str2 = null;
                                    String str3 = null;
                                    while (jsonReader.hasNext()) {
                                        String nextName2 = jsonReader.nextName();
                                        nextName2.getClass();
                                        if (!nextName2.equals("variantId")) {
                                            if (!nextName2.equals("rolloutId")) {
                                                jsonReader.skipValue();
                                            } else {
                                                str2 = jsonReader.nextString();
                                                if (str2 == null) {
                                                    throw new NullPointerException("Null rolloutId");
                                                }
                                            }
                                        } else {
                                            str3 = jsonReader.nextString();
                                            if (str3 == null) {
                                                throw new NullPointerException("Null variantId");
                                            }
                                        }
                                    }
                                    jsonReader.endObject();
                                    if (str2 != null && str3 != null) {
                                        aVar.f818a = new x(str2, str3);
                                        break;
                                    } else {
                                        StringBuilder sb2 = new StringBuilder();
                                        if (str2 == null) {
                                            sb2.append(" rolloutId");
                                        }
                                        if (str3 == null) {
                                            sb2.append(" variantId");
                                        }
                                        throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
                                    }
                                case 3:
                                    String nextString2 = jsonReader.nextString();
                                    if (nextString2 != null) {
                                        aVar.f820c = nextString2;
                                        break;
                                    } else {
                                        throw new NullPointerException("Null parameterValue");
                                    }
                                default:
                                    jsonReader.skipValue();
                                    break;
                            }
                            break;
                        case -1027290370:
                            if (nextName.equals("templateVersion")) {
                                c10 = 1;
                            }
                            switch (c10) {
                            }
                            break;
                        case 1098747284:
                            if (nextName.equals("rolloutVariant")) {
                                c10 = 2;
                            }
                            switch (c10) {
                            }
                            break;
                        case 1124454216:
                            if (nextName.equals("parameterValue")) {
                                c10 = 3;
                            }
                            switch (c10) {
                            }
                            break;
                        default:
                            switch (c10) {
                            }
                            break;
                    }
                }
                jsonReader.endObject();
                return aVar.a();
            default:
                lf.d dVar2 = bf.a.f6728a;
                jsonReader.beginObject();
                List list = null;
                int i10 = 0;
                while (jsonReader.hasNext()) {
                    String nextName3 = jsonReader.nextName();
                    nextName3.getClass();
                    nextName3.hashCode();
                    char c11 = 65535;
                    switch (nextName3.hashCode()) {
                        case -1266514778:
                            if (nextName3.equals("frames")) {
                                c11 = 0;
                            }
                            switch (c11) {
                                case 0:
                                    ArrayList arrayList = new ArrayList();
                                    jsonReader.beginArray();
                                    while (jsonReader.hasNext()) {
                                        arrayList.add(bf.a.a(jsonReader));
                                    }
                                    jsonReader.endArray();
                                    list = Collections.unmodifiableList(arrayList);
                                    if (list == null) {
                                        throw new NullPointerException("Null frames");
                                    }
                                    break;
                                case 1:
                                    str = jsonReader.nextString();
                                    if (str == null) {
                                        throw new NullPointerException("Null name");
                                    }
                                    break;
                                case 2:
                                    i10 = jsonReader.nextInt();
                                    b9 = (byte) (b9 | 1);
                                    break;
                                default:
                                    jsonReader.skipValue();
                                    break;
                            }
                        case 3373707:
                            if (nextName3.equals("name")) {
                                c11 = 1;
                            }
                            switch (c11) {
                            }
                            break;
                        case 2125650548:
                            if (nextName3.equals("importance")) {
                                c11 = 2;
                            }
                            switch (c11) {
                            }
                            break;
                        default:
                            switch (c11) {
                            }
                            break;
                    }
                }
                jsonReader.endObject();
                if (b9 == 1 && str != null && list != null) {
                    return new r(str, i10, list);
                }
                StringBuilder sb3 = new StringBuilder();
                if (str == null) {
                    sb3.append(" name");
                }
                if ((1 & b9) == 0) {
                    sb3.append(" importance");
                }
                if (list == null) {
                    sb3.append(" frames");
                }
                throw new IllegalStateException(a0.f.j("Missing required properties:", sb3));
        }
    }

    @Override // zg.f.a
    public String d(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo != null) {
            return String.valueOf(applicationInfo.targetSdkVersion);
        }
        return "";
    }

    @Override // androidx.media3.common.d.a
    public androidx.media3.common.d e(Bundle bundle) {
        Uri[] uriArr;
        long[] jArr;
        boolean z10;
        n0 a10;
        boolean z11 = true;
        switch (this.f143a) {
            case 0:
                long j10 = bundle.getLong(a.C0036a.f3884q);
                int i10 = bundle.getInt(a.C0036a.f3885r);
                int i11 = bundle.getInt(a.C0036a.f3890x);
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(a.C0036a.f3886s);
                int[] intArray = bundle.getIntArray(a.C0036a.f3887t);
                long[] longArray = bundle.getLongArray(a.C0036a.u);
                long j11 = bundle.getLong(a.C0036a.f3888v);
                boolean z12 = bundle.getBoolean(a.C0036a.f3889w);
                if (intArray == null) {
                    intArray = new int[0];
                }
                int[] iArr = intArray;
                if (parcelableArrayList == null) {
                    uriArr = new Uri[0];
                } else {
                    uriArr = (Uri[]) parcelableArrayList.toArray(new Uri[0]);
                }
                Uri[] uriArr2 = uriArr;
                if (longArray == null) {
                    jArr = new long[0];
                } else {
                    jArr = longArray;
                }
                return new a.C0036a(j10, i10, i11, iArr, uriArr2, jArr, j11, z12);
            case 1:
            case 3:
            default:
                h.c cVar = h.c.f33780y0;
                return new h.c(new h.c.a(bundle));
            case 2:
                k.b.a aVar = new k.b.a();
                k.c cVar2 = k.b.f4031f;
                long j12 = bundle.getLong(k.b.f4032i, cVar2.f4038a);
                if (j12 >= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                ac.g.c(z10);
                aVar.f4043a = j12;
                long j13 = bundle.getLong(k.b.f4033p, cVar2.f4039b);
                if (j13 != Long.MIN_VALUE && j13 < 0) {
                    z11 = false;
                }
                ac.g.c(z11);
                aVar.f4044b = j13;
                aVar.f4045c = bundle.getBoolean(k.b.f4034q, cVar2.f4040c);
                aVar.f4046d = bundle.getBoolean(k.b.f4035r, cVar2.f4041d);
                aVar.f4047e = bundle.getBoolean(k.b.f4036s, cVar2.f4042e);
                return new k.c(aVar);
            case 4:
                String str = androidx.media3.common.r.f4197e;
                if (bundle.getInt(q.f4195a, -1) != 2) {
                    z11 = false;
                }
                ac.g.c(z11);
                int i12 = bundle.getInt(androidx.media3.common.r.f4197e, 5);
                float f10 = bundle.getFloat(androidx.media3.common.r.f4198f, -1.0f);
                if (f10 == -1.0f) {
                    return new androidx.media3.common.r(i12);
                }
                return new androidx.media3.common.r(i12, f10);
            case 5:
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(u.f4237f);
                if (parcelableArrayList2 == null) {
                    t.b bVar = t.f35504b;
                    a10 = n0.f35468e;
                } else {
                    a10 = d2.a.a(androidx.media3.common.i.f3961x0, parcelableArrayList2);
                }
                return new u(bundle.getString(u.f4238i, ""), (androidx.media3.common.i[]) a10.toArray(new androidx.media3.common.i[0]));
        }
    }

    @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
    public void f(String message) {
        switch (this.f143a) {
            case 0:
                Intrinsics.checkNotNullParameter(message, "m");
                vt.a.f33658a.f("okhttp: %s", message);
                return;
            default:
                Intrinsics.checkNotNullParameter(message, "message");
                vt.a.f33658a.a(a0.a.k("OkHttp: ", message), new Object[0]);
                return;
        }
    }

    @Override // d2.j.a
    public void invoke(Object obj) {
        ((p.c) obj).U(this.f143a);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }
}
