package bf;

import a0.f;
import a2.b;
import af.a0;
import af.b;
import af.c;
import af.f0;
import af.h;
import af.i;
import af.k;
import af.l;
import af.m;
import af.n;
import af.p;
import af.q;
import af.s;
import af.t;
import af.u;
import af.v;
import af.y;
import af.z;
import android.util.Base64;
import android.util.JsonReader;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lf.d;
import lf.e;

/* compiled from: CrashlyticsReportJsonTransform.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final d f6728a;

    /* compiled from: CrashlyticsReportJsonTransform.java */
    /* renamed from: bf.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0075a<T> {
        T c(@NonNull JsonReader jsonReader);
    }

    static {
        e eVar = new e();
        af.a.f474a.a(eVar);
        eVar.f22419d = true;
        f6728a = new d(eVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x005a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static s a(JsonReader jsonReader) {
        s.a aVar = new s.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c10 = 65535;
            switch (nextName.hashCode()) {
                case -1019779949:
                    if (nextName.equals("offset")) {
                        c10 = 0;
                    }
                    switch (c10) {
                        case 0:
                            aVar.f788d = jsonReader.nextLong();
                            aVar.f790f = (byte) (aVar.f790f | 2);
                            break;
                        case 1:
                            String nextString = jsonReader.nextString();
                            if (nextString != null) {
                                aVar.f786b = nextString;
                                break;
                            } else {
                                throw new NullPointerException("Null symbol");
                            }
                        case 2:
                            aVar.f785a = jsonReader.nextLong();
                            aVar.f790f = (byte) (aVar.f790f | 1);
                            break;
                        case 3:
                            aVar.f787c = jsonReader.nextString();
                            break;
                        case 4:
                            aVar.f789e = jsonReader.nextInt();
                            aVar.f790f = (byte) (aVar.f790f | 4);
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                case -887523944:
                    if (nextName.equals("symbol")) {
                        c10 = 1;
                    }
                    switch (c10) {
                    }
                    break;
                case 3571:
                    if (nextName.equals("pc")) {
                        c10 = 2;
                    }
                    switch (c10) {
                    }
                    break;
                case 3143036:
                    if (nextName.equals("file")) {
                        c10 = 3;
                    }
                    switch (c10) {
                    }
                    break;
                case 2125650548:
                    if (nextName.equals("importance")) {
                        c10 = 4;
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
    }

    public static af.e b(JsonReader jsonReader) {
        jsonReader.beginObject();
        String str = null;
        String str2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (!nextName.equals("key")) {
                if (!nextName.equals("value")) {
                    jsonReader.skipValue();
                } else {
                    str2 = jsonReader.nextString();
                    if (str2 == null) {
                        throw new NullPointerException("Null value");
                    }
                }
            } else {
                str = jsonReader.nextString();
                if (str == null) {
                    throw new NullPointerException("Null key");
                }
            }
        }
        jsonReader.endObject();
        if (str != null && str2 != null) {
            return new af.e(str, str2);
        }
        StringBuilder sb2 = new StringBuilder();
        if (str == null) {
            sb2.append(" key");
        }
        if (str2 == null) {
            sb2.append(" value");
        }
        throw new IllegalStateException(f.j("Missing required properties:", sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x008b A[SYNTHETIC] */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c c(@NonNull JsonReader jsonReader) {
        c.a aVar = new c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c10 = 65535;
            switch (nextName.hashCode()) {
                case -1516200806:
                    if (nextName.equals("buildIdMappingForArch")) {
                        c10 = 0;
                    }
                    switch (c10) {
                        case 0:
                            aVar.f657i = d(jsonReader, new b(15));
                            break;
                        case 1:
                            aVar.f650a = jsonReader.nextInt();
                            aVar.f658j = (byte) (aVar.f658j | 1);
                            break;
                        case 2:
                            aVar.f654e = jsonReader.nextLong();
                            aVar.f658j = (byte) (aVar.f658j | 8);
                            break;
                        case 3:
                            aVar.f655f = jsonReader.nextLong();
                            aVar.f658j = (byte) (aVar.f658j | 16);
                            break;
                        case 4:
                            aVar.f656g = jsonReader.nextLong();
                            aVar.f658j = (byte) (aVar.f658j | 32);
                            break;
                        case 5:
                            String nextString = jsonReader.nextString();
                            if (nextString != null) {
                                aVar.f651b = nextString;
                                break;
                            } else {
                                throw new NullPointerException("Null processName");
                            }
                        case 6:
                            aVar.f652c = jsonReader.nextInt();
                            aVar.f658j = (byte) (aVar.f658j | 2);
                            break;
                        case 7:
                            aVar.h = jsonReader.nextString();
                            break;
                        case '\b':
                            aVar.f653d = jsonReader.nextInt();
                            aVar.f658j = (byte) (aVar.f658j | 4);
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                case 110987:
                    if (nextName.equals("pid")) {
                        c10 = 1;
                    }
                    switch (c10) {
                    }
                    break;
                case 111312:
                    if (nextName.equals("pss")) {
                        c10 = 2;
                    }
                    switch (c10) {
                    }
                    break;
                case 113234:
                    if (nextName.equals("rss")) {
                        c10 = 3;
                    }
                    switch (c10) {
                    }
                    break;
                case 55126294:
                    if (nextName.equals("timestamp")) {
                        c10 = 4;
                    }
                    switch (c10) {
                    }
                    break;
                case 202325402:
                    if (nextName.equals("processName")) {
                        c10 = 5;
                    }
                    switch (c10) {
                    }
                    break;
                case 722137681:
                    if (nextName.equals("reasonCode")) {
                        c10 = 6;
                    }
                    switch (c10) {
                    }
                    break;
                case 723857505:
                    if (nextName.equals("traceFile")) {
                        c10 = 7;
                    }
                    switch (c10) {
                    }
                    break;
                case 2125650548:
                    if (nextName.equals("importance")) {
                        c10 = '\b';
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
    }

    @NonNull
    public static <T> List<T> d(@NonNull JsonReader jsonReader, @NonNull InterfaceC0075a<T> interfaceC0075a) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(interfaceC0075a.c(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:102:0x014f. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:134:0x01f6. Please report as an issue. */
    @NonNull
    public static l e(@NonNull JsonReader jsonReader) {
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        l.a aVar = new l.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c15 = 3;
            char c16 = 4;
            char c17 = 2;
            char c18 = 1;
            switch (nextName.hashCode()) {
                case -1335157162:
                    if (nextName.equals("device")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -259312414:
                    if (nextName.equals("rollouts")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 96801:
                    if (nextName.equals("app")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 107332:
                    if (nextName.equals("log")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 3575610:
                    if (nextName.equals("type")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 55126294:
                    if (nextName.equals("timestamp")) {
                        c10 = 5;
                        break;
                    }
                    break;
            }
            c10 = 65535;
            int i10 = 16;
            if (c10 != 0) {
                if (c10 != 1) {
                    if (c10 != 2) {
                        if (c10 != 3) {
                            if (c10 != 4) {
                                if (c10 != 5) {
                                    jsonReader.skipValue();
                                } else {
                                    aVar.f739a = jsonReader.nextLong();
                                    aVar.f745g = (byte) (aVar.f745g | 1);
                                }
                            } else {
                                String nextString = jsonReader.nextString();
                                if (nextString != null) {
                                    aVar.f740b = nextString;
                                } else {
                                    throw new NullPointerException("Null type");
                                }
                            }
                        } else {
                            jsonReader.beginObject();
                            String str = null;
                            while (jsonReader.hasNext()) {
                                if (jsonReader.nextName().equals("content")) {
                                    str = jsonReader.nextString();
                                    if (str == null) {
                                        throw new NullPointerException("Null content");
                                    }
                                } else {
                                    jsonReader.skipValue();
                                }
                            }
                            jsonReader.endObject();
                            if (str != null) {
                                aVar.f743e = new v(str);
                            } else {
                                throw new IllegalStateException("Missing required properties: content");
                            }
                        }
                    } else {
                        jsonReader.beginObject();
                        byte b9 = 0;
                        t tVar = null;
                        List list = null;
                        int i11 = 0;
                        List list2 = null;
                        List list3 = null;
                        Boolean bool = null;
                        n nVar = null;
                        while (jsonReader.hasNext()) {
                            String nextName2 = jsonReader.nextName();
                            nextName2.getClass();
                            switch (nextName2.hashCode()) {
                                case -1405314732:
                                    if (nextName2.equals("appProcessDetails")) {
                                        c11 = 0;
                                        break;
                                    }
                                    break;
                                case -1332194002:
                                    if (nextName2.equals("background")) {
                                        c11 = c18;
                                        break;
                                    }
                                    break;
                                case -1090974952:
                                    if (nextName2.equals("execution")) {
                                        c11 = c17;
                                        break;
                                    }
                                    break;
                                case -80231855:
                                    if (nextName2.equals("internalKeys")) {
                                        c11 = c15;
                                        break;
                                    }
                                    break;
                                case 555169704:
                                    if (nextName2.equals("customAttributes")) {
                                        c11 = c16;
                                        break;
                                    }
                                    break;
                                case 928737948:
                                    if (nextName2.equals("uiOrientation")) {
                                        c11 = 5;
                                        break;
                                    }
                                    break;
                                case 1847730860:
                                    if (nextName2.equals("currentProcessDetails")) {
                                        c11 = 6;
                                        break;
                                    }
                                    break;
                            }
                            c11 = 65535;
                            switch (c11) {
                                case 0:
                                    ArrayList arrayList = new ArrayList();
                                    jsonReader.beginArray();
                                    while (jsonReader.hasNext()) {
                                        arrayList.add(g(jsonReader));
                                    }
                                    jsonReader.endArray();
                                    list = Collections.unmodifiableList(arrayList);
                                    c15 = 3;
                                    c16 = 4;
                                    c17 = 2;
                                    c18 = 1;
                                case 1:
                                    bool = Boolean.valueOf(jsonReader.nextBoolean());
                                    c15 = 3;
                                    c16 = 4;
                                    c17 = 2;
                                    c18 = 1;
                                case 2:
                                    jsonReader.beginObject();
                                    List list4 = null;
                                    p pVar = null;
                                    c cVar = null;
                                    q qVar = null;
                                    List list5 = null;
                                    while (jsonReader.hasNext()) {
                                        String nextName3 = jsonReader.nextName();
                                        nextName3.getClass();
                                        switch (nextName3.hashCode()) {
                                            case -1375141843:
                                                if (nextName3.equals("appExitInfo")) {
                                                    c12 = 0;
                                                    break;
                                                }
                                                break;
                                            case -1337936983:
                                                if (nextName3.equals("threads")) {
                                                    c12 = c18;
                                                    break;
                                                }
                                                break;
                                            case -902467928:
                                                if (nextName3.equals("signal")) {
                                                    c12 = c17;
                                                    break;
                                                }
                                                break;
                                            case 937615455:
                                                if (nextName3.equals("binaries")) {
                                                    c12 = c15;
                                                    break;
                                                }
                                                break;
                                            case 1481625679:
                                                if (nextName3.equals("exception")) {
                                                    c12 = c16;
                                                    break;
                                                }
                                                break;
                                        }
                                        c12 = 65535;
                                        switch (c12) {
                                            case 0:
                                                cVar = c(jsonReader);
                                                c15 = 3;
                                                c16 = 4;
                                                c17 = 2;
                                                c18 = 1;
                                            case 1:
                                                list4 = d(jsonReader, new a2.c(17));
                                                c15 = 3;
                                                c16 = 4;
                                                c17 = 2;
                                                c18 = 1;
                                            case 2:
                                                jsonReader.beginObject();
                                                long j10 = 0;
                                                String str2 = null;
                                                String str3 = null;
                                                byte b10 = 0;
                                                while (jsonReader.hasNext()) {
                                                    String nextName4 = jsonReader.nextName();
                                                    nextName4.getClass();
                                                    switch (nextName4.hashCode()) {
                                                        case -1147692044:
                                                            if (nextName4.equals("address")) {
                                                                c13 = 0;
                                                                break;
                                                            }
                                                            break;
                                                        case 3059181:
                                                            if (nextName4.equals("code")) {
                                                                c13 = 1;
                                                                break;
                                                            }
                                                            break;
                                                        case 3373707:
                                                            if (nextName4.equals("name")) {
                                                                c13 = 2;
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                    c13 = 65535;
                                                    switch (c13) {
                                                        case 0:
                                                            j10 = jsonReader.nextLong();
                                                            b10 = (byte) (b10 | 1);
                                                            break;
                                                        case 1:
                                                            str3 = jsonReader.nextString();
                                                            if (str3 == null) {
                                                                throw new NullPointerException("Null code");
                                                            }
                                                            break;
                                                        case 2:
                                                            str2 = jsonReader.nextString();
                                                            if (str2 == null) {
                                                                throw new NullPointerException("Null name");
                                                            }
                                                            break;
                                                        default:
                                                            jsonReader.skipValue();
                                                            break;
                                                    }
                                                }
                                                jsonReader.endObject();
                                                if (b10 == 1 && str2 != null && str3 != null) {
                                                    qVar = new q(str2, str3, j10);
                                                    c15 = 3;
                                                    c16 = 4;
                                                    c17 = 2;
                                                    c18 = 1;
                                                } else {
                                                    StringBuilder sb2 = new StringBuilder();
                                                    if (str2 == null) {
                                                        sb2.append(" name");
                                                    }
                                                    if (str3 == null) {
                                                        sb2.append(" code");
                                                    }
                                                    if ((1 & b10) == 0) {
                                                        sb2.append(" address");
                                                    }
                                                    throw new IllegalStateException(f.j("Missing required properties:", sb2));
                                                }
                                                break;
                                            case 3:
                                                list5 = d(jsonReader, new a2.d(15));
                                                if (list5 == null) {
                                                    throw new NullPointerException("Null binaries");
                                                }
                                            case 4:
                                                pVar = f(jsonReader);
                                            default:
                                                jsonReader.skipValue();
                                                c16 = 4;
                                                c17 = 2;
                                                c18 = 1;
                                        }
                                    }
                                    jsonReader.endObject();
                                    if (qVar != null && list5 != null) {
                                        nVar = new n(list4, pVar, cVar, qVar, list5);
                                        c15 = 3;
                                        c16 = 4;
                                        c17 = 2;
                                        c18 = 1;
                                    } else {
                                        StringBuilder sb3 = new StringBuilder();
                                        if (qVar == null) {
                                            sb3.append(" signal");
                                        }
                                        if (list5 == null) {
                                            sb3.append(" binaries");
                                        }
                                        throw new IllegalStateException(f.j("Missing required properties:", sb3));
                                    }
                                    break;
                                case 3:
                                    ArrayList arrayList2 = new ArrayList();
                                    jsonReader.beginArray();
                                    while (jsonReader.hasNext()) {
                                        arrayList2.add(b(jsonReader));
                                    }
                                    jsonReader.endArray();
                                    list3 = Collections.unmodifiableList(arrayList2);
                                case 4:
                                    list2 = d(jsonReader, new a2.d(14));
                                case 5:
                                    b9 = (byte) (b9 | 1);
                                    i11 = jsonReader.nextInt();
                                case 6:
                                    tVar = g(jsonReader);
                                default:
                                    jsonReader.skipValue();
                                    c15 = 3;
                                    c16 = 4;
                                    c17 = 2;
                                    c18 = 1;
                            }
                        }
                        jsonReader.endObject();
                        if (b9 == 1 && nVar != null) {
                            aVar.f741c = new m(nVar, list2, list3, bool, tVar, list, i11);
                        } else {
                            StringBuilder sb4 = new StringBuilder();
                            if (nVar == null) {
                                sb4.append(" execution");
                            }
                            if ((1 & b9) == 0) {
                                sb4.append(" uiOrientation");
                            }
                            throw new IllegalStateException(f.j("Missing required properties:", sb4));
                        }
                    }
                } else {
                    jsonReader.beginObject();
                    List list6 = null;
                    while (jsonReader.hasNext()) {
                        String nextName5 = jsonReader.nextName();
                        nextName5.getClass();
                        if (!nextName5.equals("assignments")) {
                            jsonReader.skipValue();
                        } else {
                            list6 = d(jsonReader, new a2.c(i10));
                            if (list6 == null) {
                                throw new NullPointerException("Null rolloutAssignments");
                            }
                        }
                    }
                    jsonReader.endObject();
                    if (list6 != null) {
                        aVar.f744f = new y(list6);
                    } else {
                        throw new IllegalStateException("Missing required properties: rolloutAssignments");
                    }
                }
            } else {
                u.a aVar2 = new u.a();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String nextName6 = jsonReader.nextName();
                    nextName6.getClass();
                    switch (nextName6.hashCode()) {
                        case -1708606089:
                            if (nextName6.equals("batteryLevel")) {
                                c14 = 0;
                                break;
                            }
                            break;
                        case -1455558134:
                            if (nextName6.equals("batteryVelocity")) {
                                c14 = 1;
                                break;
                            }
                            break;
                        case -1439500848:
                            if (nextName6.equals("orientation")) {
                                c14 = 2;
                                break;
                            }
                            break;
                        case 279795450:
                            if (nextName6.equals("diskUsed")) {
                                c14 = 3;
                                break;
                            }
                            break;
                        case 976541947:
                            if (nextName6.equals("ramUsed")) {
                                c14 = 4;
                                break;
                            }
                            break;
                        case 1516795582:
                            if (nextName6.equals("proximityOn")) {
                                c14 = 5;
                                break;
                            }
                            break;
                    }
                    c14 = 65535;
                    switch (c14) {
                        case 0:
                            aVar2.f806a = Double.valueOf(jsonReader.nextDouble());
                            break;
                        case 1:
                            aVar2.f807b = jsonReader.nextInt();
                            aVar2.f812g = (byte) (aVar2.f812g | 1);
                            break;
                        case 2:
                            aVar2.f809d = jsonReader.nextInt();
                            aVar2.f812g = (byte) (aVar2.f812g | 4);
                            break;
                        case 3:
                            aVar2.f811f = jsonReader.nextLong();
                            aVar2.f812g = (byte) (aVar2.f812g | 16);
                            break;
                        case 4:
                            aVar2.f810e = jsonReader.nextLong();
                            aVar2.f812g = (byte) (aVar2.f812g | 8);
                            break;
                        case 5:
                            aVar2.f808c = jsonReader.nextBoolean();
                            aVar2.f812g = (byte) (aVar2.f812g | 2);
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                aVar.f742d = aVar2.a();
            }
        }
        jsonReader.endObject();
        return aVar.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x005d A[SYNTHETIC] */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static p f(@NonNull JsonReader jsonReader) {
        jsonReader.beginObject();
        byte b9 = 0;
        int i10 = 0;
        String str = null;
        String str2 = null;
        List list = null;
        p pVar = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            nextName.hashCode();
            char c10 = 65535;
            switch (nextName.hashCode()) {
                case -1266514778:
                    if (nextName.equals("frames")) {
                        c10 = 0;
                    }
                    switch (c10) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                arrayList.add(a(jsonReader));
                            }
                            jsonReader.endArray();
                            list = Collections.unmodifiableList(arrayList);
                            if (list == null) {
                                throw new NullPointerException("Null frames");
                            }
                            break;
                        case 1:
                            str2 = jsonReader.nextString();
                            break;
                        case 2:
                            str = jsonReader.nextString();
                            if (str == null) {
                                throw new NullPointerException("Null type");
                            }
                            break;
                        case 3:
                            pVar = f(jsonReader);
                            break;
                        case 4:
                            i10 = jsonReader.nextInt();
                            b9 = (byte) (b9 | 1);
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                case -934964668:
                    if (nextName.equals("reason")) {
                        c10 = 1;
                    }
                    switch (c10) {
                    }
                    break;
                case 3575610:
                    if (nextName.equals("type")) {
                        c10 = 2;
                    }
                    switch (c10) {
                    }
                    break;
                case 91997906:
                    if (nextName.equals("causedBy")) {
                        c10 = 3;
                    }
                    switch (c10) {
                    }
                    break;
                case 581754413:
                    if (nextName.equals("overflowCount")) {
                        c10 = 4;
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
        if (b9 == 1 && str != null && list != null) {
            return new p(str, str2, list, pVar, i10);
        }
        StringBuilder sb2 = new StringBuilder();
        if (str == null) {
            sb2.append(" type");
        }
        if (list == null) {
            sb2.append(" frames");
        }
        if ((b9 & 1) == 0) {
            sb2.append(" overflowCount");
        }
        throw new IllegalStateException(f.j("Missing required properties:", sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004e A[SYNTHETIC] */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static t g(@NonNull JsonReader jsonReader) {
        t.a aVar = new t.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c10 = 65535;
            switch (nextName.hashCode()) {
                case 110987:
                    if (nextName.equals("pid")) {
                        c10 = 0;
                    }
                    switch (c10) {
                        case 0:
                            aVar.f796b = jsonReader.nextInt();
                            aVar.f799e = (byte) (aVar.f799e | 1);
                            break;
                        case 1:
                            String nextString = jsonReader.nextString();
                            if (nextString != null) {
                                aVar.f795a = nextString;
                                break;
                            } else {
                                throw new NullPointerException("Null processName");
                            }
                        case 2:
                            aVar.f798d = jsonReader.nextBoolean();
                            aVar.f799e = (byte) (aVar.f799e | 4);
                            break;
                        case 3:
                            aVar.f797c = jsonReader.nextInt();
                            aVar.f799e = (byte) (aVar.f799e | 2);
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                case 202325402:
                    if (nextName.equals("processName")) {
                        c10 = 1;
                    }
                    switch (c10) {
                    }
                    break;
                case 1694598382:
                    if (nextName.equals("defaultProcess")) {
                        c10 = 2;
                    }
                    switch (c10) {
                    }
                    break;
                case 2125650548:
                    if (nextName.equals("importance")) {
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
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x00e4. Please report as an issue. */
    @NonNull
    public static af.b h(@NonNull JsonReader jsonReader) {
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        Charset charset = f0.f683a;
        b.a aVar = new b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName.hashCode()) {
                case -2118372775:
                    if (nextName.equals("ndkPayload")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1962630338:
                    if (nextName.equals("sdkVersion")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -1907185581:
                    if (nextName.equals("appQualitySessionId")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case -1375141843:
                    if (nextName.equals("appExitInfo")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case -911706486:
                    if (nextName.equals("buildVersion")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case -401988390:
                    if (nextName.equals("firebaseAuthenticationToken")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 344431858:
                    if (nextName.equals("gmpAppId")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 719853845:
                    if (nextName.equals("installationUuid")) {
                        c10 = 7;
                        break;
                    }
                    break;
                case 1047652060:
                    if (nextName.equals("firebaseInstallationId")) {
                        c10 = '\b';
                        break;
                    }
                    break;
                case 1874684019:
                    if (nextName.equals("platform")) {
                        c10 = '\t';
                        break;
                    }
                    break;
                case 1975623094:
                    if (nextName.equals("displayVersion")) {
                        c10 = '\n';
                        break;
                    }
                    break;
                case 1984987798:
                    if (nextName.equals("session")) {
                        c10 = 11;
                        break;
                    }
                    break;
            }
            c10 = 65535;
            List list = null;
            switch (c10) {
                case 0:
                    jsonReader.beginObject();
                    String str = null;
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.getClass();
                        if (!nextName2.equals("files")) {
                            if (!nextName2.equals("orgId")) {
                                jsonReader.skipValue();
                            } else {
                                str = jsonReader.nextString();
                            }
                        } else {
                            list = d(jsonReader, new a2.b(14));
                            if (list == null) {
                                throw new NullPointerException("Null files");
                            }
                        }
                    }
                    jsonReader.endObject();
                    if (list != null) {
                        aVar.f636k = new af.f(list, str);
                        break;
                    } else {
                        throw new IllegalStateException("Missing required properties: files");
                    }
                case 1:
                    String nextString = jsonReader.nextString();
                    if (nextString != null) {
                        aVar.f627a = nextString;
                        break;
                    } else {
                        throw new NullPointerException("Null sdkVersion");
                    }
                case 2:
                    aVar.f633g = jsonReader.nextString();
                    break;
                case 3:
                    aVar.f637l = c(jsonReader);
                    break;
                case 4:
                    String nextString2 = jsonReader.nextString();
                    if (nextString2 != null) {
                        aVar.h = nextString2;
                        break;
                    } else {
                        throw new NullPointerException("Null buildVersion");
                    }
                case 5:
                    aVar.f632f = jsonReader.nextString();
                    break;
                case 6:
                    String nextString3 = jsonReader.nextString();
                    if (nextString3 != null) {
                        aVar.f628b = nextString3;
                        break;
                    } else {
                        throw new NullPointerException("Null gmpAppId");
                    }
                case 7:
                    String nextString4 = jsonReader.nextString();
                    if (nextString4 != null) {
                        aVar.f630d = nextString4;
                        break;
                    } else {
                        throw new NullPointerException("Null installationUuid");
                    }
                case '\b':
                    aVar.f631e = jsonReader.nextString();
                    break;
                case '\t':
                    aVar.f629c = jsonReader.nextInt();
                    aVar.f638m = (byte) (aVar.f638m | 1);
                    break;
                case '\n':
                    String nextString5 = jsonReader.nextString();
                    if (nextString5 != null) {
                        aVar.f634i = nextString5;
                        break;
                    } else {
                        throw new NullPointerException("Null displayVersion");
                    }
                case 11:
                    h.a aVar2 = new h.a();
                    aVar2.f702f = false;
                    aVar2.f708m = (byte) (aVar2.f708m | 2);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        nextName3.getClass();
                        switch (nextName3.hashCode()) {
                            case -2128794476:
                                if (nextName3.equals("startedAt")) {
                                    c11 = 0;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -1907185581:
                                if (nextName3.equals("appQualitySessionId")) {
                                    c11 = 1;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -1618432855:
                                if (nextName3.equals("identifier")) {
                                    c11 = 2;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -1606742899:
                                if (nextName3.equals("endedAt")) {
                                    c11 = 3;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -1335157162:
                                if (nextName3.equals("device")) {
                                    c11 = 4;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case -1291329255:
                                if (nextName3.equals("events")) {
                                    c11 = 5;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 3556:
                                if (nextName3.equals("os")) {
                                    c11 = 6;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 96801:
                                if (nextName3.equals("app")) {
                                    c11 = 7;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 3599307:
                                if (nextName3.equals("user")) {
                                    c11 = '\b';
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 286956243:
                                if (nextName3.equals("generator")) {
                                    c11 = '\t';
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 1025385094:
                                if (nextName3.equals("crashed")) {
                                    c11 = '\n';
                                    break;
                                }
                                c11 = 65535;
                                break;
                            case 2047016109:
                                if (nextName3.equals("generatorType")) {
                                    c11 = 11;
                                    break;
                                }
                                c11 = 65535;
                                break;
                            default:
                                c11 = 65535;
                                break;
                        }
                        switch (c11) {
                            case 0:
                                aVar2.f700d = jsonReader.nextLong();
                                aVar2.f708m = (byte) (aVar2.f708m | 1);
                                break;
                            case 1:
                                aVar2.f699c = jsonReader.nextString();
                                break;
                            case 2:
                                aVar2.f698b = new String(Base64.decode(jsonReader.nextString(), 2), f0.f683a);
                                break;
                            case 3:
                                aVar2.f701e = Long.valueOf(jsonReader.nextLong());
                                break;
                            case 4:
                                k.a aVar3 = new k.a();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName4 = jsonReader.nextName();
                                    nextName4.getClass();
                                    switch (nextName4.hashCode()) {
                                        case -1981332476:
                                            if (nextName4.equals("simulator")) {
                                                c12 = 0;
                                                break;
                                            }
                                            break;
                                        case -1969347631:
                                            if (nextName4.equals("manufacturer")) {
                                                c12 = 1;
                                                break;
                                            }
                                            break;
                                        case 112670:
                                            if (nextName4.equals("ram")) {
                                                c12 = 2;
                                                break;
                                            }
                                            break;
                                        case 3002454:
                                            if (nextName4.equals("arch")) {
                                                c12 = 3;
                                                break;
                                            }
                                            break;
                                        case 81784169:
                                            if (nextName4.equals("diskSpace")) {
                                                c12 = 4;
                                                break;
                                            }
                                            break;
                                        case 94848180:
                                            if (nextName4.equals("cores")) {
                                                c12 = 5;
                                                break;
                                            }
                                            break;
                                        case 104069929:
                                            if (nextName4.equals("model")) {
                                                c12 = 6;
                                                break;
                                            }
                                            break;
                                        case 109757585:
                                            if (nextName4.equals("state")) {
                                                c12 = 7;
                                                break;
                                            }
                                            break;
                                        case 2078953423:
                                            if (nextName4.equals("modelClass")) {
                                                c12 = '\b';
                                                break;
                                            }
                                            break;
                                    }
                                    c12 = 65535;
                                    switch (c12) {
                                        case 0:
                                            aVar3.f729f = jsonReader.nextBoolean();
                                            aVar3.f732j = (byte) (aVar3.f732j | 16);
                                            break;
                                        case 1:
                                            String nextString6 = jsonReader.nextString();
                                            if (nextString6 != null) {
                                                aVar3.h = nextString6;
                                                break;
                                            } else {
                                                throw new NullPointerException("Null manufacturer");
                                            }
                                        case 2:
                                            aVar3.f727d = jsonReader.nextLong();
                                            aVar3.f732j = (byte) (aVar3.f732j | 4);
                                            break;
                                        case 3:
                                            aVar3.f724a = jsonReader.nextInt();
                                            aVar3.f732j = (byte) (aVar3.f732j | 1);
                                            break;
                                        case 4:
                                            aVar3.f728e = jsonReader.nextLong();
                                            aVar3.f732j = (byte) (aVar3.f732j | 8);
                                            break;
                                        case 5:
                                            aVar3.f726c = jsonReader.nextInt();
                                            aVar3.f732j = (byte) (aVar3.f732j | 2);
                                            break;
                                        case 6:
                                            String nextString7 = jsonReader.nextString();
                                            if (nextString7 != null) {
                                                aVar3.f725b = nextString7;
                                                break;
                                            } else {
                                                throw new NullPointerException("Null model");
                                            }
                                        case 7:
                                            aVar3.f730g = jsonReader.nextInt();
                                            aVar3.f732j = (byte) (aVar3.f732j | 32);
                                            break;
                                        case '\b':
                                            String nextString8 = jsonReader.nextString();
                                            if (nextString8 != null) {
                                                aVar3.f731i = nextString8;
                                                break;
                                            } else {
                                                throw new NullPointerException("Null modelClass");
                                            }
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                aVar2.f705j = aVar3.a();
                                break;
                            case 5:
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(e(jsonReader));
                                }
                                jsonReader.endArray();
                                aVar2.f706k = Collections.unmodifiableList(arrayList);
                                break;
                            case 6:
                                z.a aVar4 = new z.a();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName5 = jsonReader.nextName();
                                    nextName5.getClass();
                                    switch (nextName5.hashCode()) {
                                        case -911706486:
                                            if (nextName5.equals("buildVersion")) {
                                                c13 = 0;
                                                break;
                                            }
                                            break;
                                        case -293026577:
                                            if (nextName5.equals("jailbroken")) {
                                                c13 = 1;
                                                break;
                                            }
                                            break;
                                        case 351608024:
                                            if (nextName5.equals("version")) {
                                                c13 = 2;
                                                break;
                                            }
                                            break;
                                        case 1874684019:
                                            if (nextName5.equals("platform")) {
                                                c13 = 3;
                                                break;
                                            }
                                            break;
                                    }
                                    c13 = 65535;
                                    switch (c13) {
                                        case 0:
                                            String nextString9 = jsonReader.nextString();
                                            if (nextString9 != null) {
                                                aVar4.f832c = nextString9;
                                                break;
                                            } else {
                                                throw new NullPointerException("Null buildVersion");
                                            }
                                        case 1:
                                            aVar4.f833d = jsonReader.nextBoolean();
                                            aVar4.f834e = (byte) (aVar4.f834e | 2);
                                            break;
                                        case 2:
                                            String nextString10 = jsonReader.nextString();
                                            if (nextString10 != null) {
                                                aVar4.f831b = nextString10;
                                                break;
                                            } else {
                                                throw new NullPointerException("Null version");
                                            }
                                        case 3:
                                            aVar4.f830a = jsonReader.nextInt();
                                            aVar4.f834e = (byte) (aVar4.f834e | 1);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                aVar2.f704i = aVar4.a();
                                break;
                            case 7:
                                jsonReader.beginObject();
                                String str2 = null;
                                String str3 = null;
                                String str4 = null;
                                String str5 = null;
                                String str6 = null;
                                String str7 = null;
                                while (jsonReader.hasNext()) {
                                    String nextName6 = jsonReader.nextName();
                                    nextName6.getClass();
                                    switch (nextName6.hashCode()) {
                                        case -1618432855:
                                            if (nextName6.equals("identifier")) {
                                                c14 = 0;
                                                break;
                                            }
                                            break;
                                        case -519438642:
                                            if (nextName6.equals("developmentPlatform")) {
                                                c14 = 1;
                                                break;
                                            }
                                            break;
                                        case 213652010:
                                            if (nextName6.equals("developmentPlatformVersion")) {
                                                c14 = 2;
                                                break;
                                            }
                                            break;
                                        case 351608024:
                                            if (nextName6.equals("version")) {
                                                c14 = 3;
                                                break;
                                            }
                                            break;
                                        case 719853845:
                                            if (nextName6.equals("installationUuid")) {
                                                c14 = 4;
                                                break;
                                            }
                                            break;
                                        case 1975623094:
                                            if (nextName6.equals("displayVersion")) {
                                                c14 = 5;
                                                break;
                                            }
                                            break;
                                    }
                                    c14 = 65535;
                                    switch (c14) {
                                        case 0:
                                            str2 = jsonReader.nextString();
                                            if (str2 == null) {
                                                throw new NullPointerException("Null identifier");
                                            }
                                            break;
                                        case 1:
                                            str6 = jsonReader.nextString();
                                            break;
                                        case 2:
                                            str7 = jsonReader.nextString();
                                            break;
                                        case 3:
                                            str3 = jsonReader.nextString();
                                            if (str3 == null) {
                                                throw new NullPointerException("Null version");
                                            }
                                            break;
                                        case 4:
                                            str5 = jsonReader.nextString();
                                            break;
                                        case 5:
                                            str4 = jsonReader.nextString();
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                if (str2 != null && str3 != null) {
                                    aVar2.f703g = new i(str2, str3, str4, str5, str6, str7);
                                    break;
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    if (str2 == null) {
                                        sb2.append(" identifier");
                                    }
                                    if (str3 == null) {
                                        sb2.append(" version");
                                    }
                                    throw new IllegalStateException(f.j("Missing required properties:", sb2));
                                }
                                break;
                            case '\b':
                                jsonReader.beginObject();
                                String str8 = null;
                                while (jsonReader.hasNext()) {
                                    if (jsonReader.nextName().equals("identifier")) {
                                        str8 = jsonReader.nextString();
                                        if (str8 == null) {
                                            throw new NullPointerException("Null identifier");
                                        }
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                if (str8 != null) {
                                    aVar2.h = new a0(str8);
                                    break;
                                } else {
                                    throw new IllegalStateException("Missing required properties: identifier");
                                }
                            case '\t':
                                String nextString11 = jsonReader.nextString();
                                if (nextString11 != null) {
                                    aVar2.f697a = nextString11;
                                    break;
                                } else {
                                    throw new NullPointerException("Null generator");
                                }
                            case '\n':
                                aVar2.f702f = jsonReader.nextBoolean();
                                aVar2.f708m = (byte) (aVar2.f708m | 2);
                                break;
                            case 11:
                                aVar2.f707l = jsonReader.nextInt();
                                aVar2.f708m = (byte) (aVar2.f708m | 4);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    aVar.f635j = aVar2.a();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVar.a();
    }

    @NonNull
    public static af.b i(@NonNull String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                af.b h = h(jsonReader);
                jsonReader.close();
                return h;
            } finally {
            }
        } catch (IllegalStateException e10) {
            throw new IOException(e10);
        }
    }
}
