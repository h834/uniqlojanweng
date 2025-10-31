package o1;

import a2.p;
import ac.g;
import android.os.Looper;
import com.google.android.gms.internal.measurement.zzng;
import com.google.android.gms.internal.measurement.zznm;
import com.google.android.gms.internal.measurement.zznr;
import com.google.android.gms.internal.measurement.zznx;
import com.google.android.gms.internal.measurement.zzod;
import com.google.android.gms.internal.measurement.zzoe;
import com.google.android.gms.internal.measurement.zzow;
import com.google.android.gms.internal.measurement.zzph;
import com.google.android.gms.internal.measurement.zzpn;
import com.google.android.gms.internal.measurement.zzpo;
import com.google.android.gms.internal.measurement.zzpu;
import com.google.android.gms.internal.p002firebaseauthapi.zzag;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuthException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import sh.o;
import wh.e;
import wh.f;
import yb.b0;
import yb.j0;
import yb.k0;

/* compiled from: Utf8Safe.java */
/* loaded from: classes.dex */
public final class d implements j0, Continuation, o, ei.b {

    /* renamed from: b, reason: collision with root package name */
    public static d f25539b;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25540a;

    public d() {
        this.f25540a = 0;
    }

    public static boolean b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }

    @Override // ei.b
    public final void a(ei.c cVar) {
        int i10;
        boolean z10;
        boolean z11;
        int i11 = cVar.f12974f;
        String str = cVar.f12969a;
        int length = str.length();
        boolean z12 = true;
        if (i11 < length) {
            char charAt = str.charAt(i11);
            i10 = 0;
            while (true) {
                if (charAt >= '0' && charAt <= '9') {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11 || i11 >= length) {
                    break;
                }
                i10++;
                i11++;
                if (i11 < length) {
                    charAt = str.charAt(i11);
                }
            }
        } else {
            i10 = 0;
        }
        if (i10 >= 2) {
            char charAt2 = str.charAt(cVar.f12974f);
            char charAt3 = str.charAt(cVar.f12974f + 1);
            if (charAt2 >= '0' && charAt2 <= '9') {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (charAt3 < '0' || charAt3 > '9') {
                    z12 = false;
                }
                if (z12) {
                    cVar.e((char) ((charAt3 - '0') + ((charAt2 - '0') * 10) + 130));
                    cVar.f12974f += 2;
                    return;
                }
            }
            throw new IllegalArgumentException("not digits: " + charAt2 + charAt3);
        }
        char b9 = cVar.b();
        int v4 = g.v(str, cVar.f12974f, 0);
        if (v4 != 0) {
            if (v4 != 1) {
                if (v4 != 2) {
                    if (v4 != 3) {
                        if (v4 != 4) {
                            if (v4 == 5) {
                                cVar.e((char) 231);
                                cVar.f12975g = 5;
                                return;
                            }
                            throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(v4)));
                        }
                        cVar.e((char) 240);
                        cVar.f12975g = 4;
                        return;
                    }
                    cVar.e((char) 238);
                    cVar.f12975g = 3;
                    return;
                }
                cVar.e((char) 239);
                cVar.f12975g = 2;
                return;
            }
            cVar.e((char) 230);
            cVar.f12975g = 1;
            return;
        }
        if (g.s(b9)) {
            cVar.e((char) 235);
            cVar.e((char) ((b9 - 128) + 1));
            cVar.f12974f++;
        } else {
            cVar.e((char) (b9 + 1));
            cVar.f12974f++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0449  */
    @Override // sh.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zh.b e(String str, sh.a aVar, int i10, int i11, HashMap hashMap) {
        int i12;
        byte[] bArr;
        int i13;
        int i14;
        int i15;
        boolean z10;
        int i16;
        zh.a aVar2;
        int i17;
        int i18;
        zh.a J;
        int i19;
        int i20;
        int i21;
        byte b9;
        int i22;
        int i23;
        Charset charset = StandardCharsets.ISO_8859_1;
        int i24 = 33;
        if (hashMap != null) {
            sh.d dVar = sh.d.CHARACTER_SET;
            if (hashMap.containsKey(dVar)) {
                charset = Charset.forName(hashMap.get(dVar).toString());
            }
            sh.d dVar2 = sh.d.ERROR_CORRECTION;
            if (hashMap.containsKey(dVar2)) {
                i24 = Integer.parseInt(hashMap.get(dVar2).toString());
            }
            sh.d dVar3 = sh.d.AZTEC_LAYERS;
            if (hashMap.containsKey(dVar3)) {
                i12 = Integer.parseInt(hashMap.get(dVar3).toString());
                if (aVar != sh.a.AZTEC) {
                    wh.c cVar = new wh.c(str.getBytes(charset));
                    List<e> singletonList = Collections.singletonList(e.f34257e);
                    int i25 = 0;
                    while (true) {
                        bArr = cVar.f34254a;
                        i13 = 32;
                        int i26 = 4;
                        int i27 = 2;
                        int i28 = 1;
                        if (i25 >= bArr.length) {
                            break;
                        }
                        int i29 = i25 + 1;
                        if (i29 < bArr.length) {
                            b9 = bArr[i29];
                        } else {
                            b9 = 0;
                        }
                        byte b10 = bArr[i25];
                        if (b10 != 13) {
                            if (b10 != 44) {
                                if (b10 != 46) {
                                    if (b10 == 58 && b9 == 32) {
                                        i22 = 5;
                                    }
                                    i22 = 0;
                                } else {
                                    if (b9 == 32) {
                                        i22 = 3;
                                    }
                                    i22 = 0;
                                }
                            } else {
                                if (b9 == 32) {
                                    i22 = 4;
                                }
                                i22 = 0;
                            }
                        } else {
                            if (b9 == 10) {
                                i22 = 2;
                            }
                            i22 = 0;
                        }
                        if (i22 > 0) {
                            LinkedList linkedList = new LinkedList();
                            for (e eVar : singletonList) {
                                e b11 = eVar.b(i25);
                                linkedList.add(b11.d(4, i22));
                                if (eVar.f34258a != 4) {
                                    linkedList.add(b11.e(4, i22));
                                }
                                if (i22 == 3 || i22 == 4) {
                                    linkedList.add(b11.d(2, 16 - i22).d(2, 1));
                                }
                                if (eVar.f34260c > 0) {
                                    linkedList.add(eVar.a(i25).a(i29));
                                }
                            }
                            singletonList = wh.c.a(linkedList);
                            i25 = i29;
                        } else {
                            LinkedList linkedList2 = new LinkedList();
                            for (e eVar2 : singletonList) {
                                char c10 = (char) (bArr[i25] & 255);
                                int i30 = eVar2.f34258a;
                                int[][] iArr = wh.c.f34252d;
                                if (iArr[i30][c10] <= 0) {
                                    i28 = 0;
                                }
                                int i31 = 0;
                                e eVar3 = null;
                                while (true) {
                                    i23 = eVar2.f34258a;
                                    if (i31 > i26) {
                                        break;
                                    }
                                    int i32 = iArr[i31][c10];
                                    if (i32 > 0) {
                                        if (eVar3 == null) {
                                            eVar3 = eVar2.b(i25);
                                        }
                                        if (i28 == 0 || i31 == i23 || i31 == i27) {
                                            linkedList2.add(eVar3.d(i31, i32));
                                        }
                                        if (i28 == 0 && wh.c.f34253e[i23][i31] >= 0) {
                                            linkedList2.add(eVar3.e(i31, i32));
                                        }
                                    }
                                    i31++;
                                    i26 = 4;
                                    i27 = 2;
                                }
                                if (eVar2.f34260c > 0 || iArr[i23][c10] == 0) {
                                    linkedList2.add(eVar2.a(i25));
                                }
                                i26 = 4;
                                i27 = 2;
                                i28 = 1;
                            }
                            singletonList = wh.c.a(linkedList2);
                            i28 = 1;
                        }
                        i25 += i28;
                    }
                    e eVar4 = (e) Collections.min(singletonList, new wh.b());
                    eVar4.getClass();
                    LinkedList linkedList3 = new LinkedList();
                    for (f fVar = eVar4.b(bArr.length).f34259b; fVar != null; fVar = fVar.f34263a) {
                        linkedList3.addFirst(fVar);
                    }
                    zh.a aVar3 = new zh.a();
                    Iterator it = linkedList3.iterator();
                    while (it.hasNext()) {
                        ((f) it.next()).a(aVar3, bArr);
                    }
                    int i33 = aVar3.f38383b;
                    int i34 = 11;
                    int a10 = p.a(i24, i33, 100, 11);
                    int i35 = i33 + a10;
                    int[] iArr2 = a7.g.G;
                    if (i12 != 0) {
                        if (i12 < 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        i17 = Math.abs(i12);
                        if (z10) {
                            i13 = 4;
                        }
                        if (i17 <= i13) {
                            if (z10) {
                                i21 = 88;
                            } else {
                                i21 = 112;
                            }
                            i18 = (i21 + (i17 << 4)) * i17;
                            i16 = iArr2[i17];
                            int i36 = i18 - (i18 % i16);
                            aVar2 = a7.g.O(i16, aVar3);
                            int i37 = aVar2.f38383b;
                            if (a10 + i37 <= i36) {
                                if (z10 && i37 > (i16 << 6)) {
                                    throw new IllegalArgumentException("Data to large for user specified layer");
                                }
                            } else {
                                throw new IllegalArgumentException("Data to large for user specified layer");
                            }
                        } else {
                            throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i12)));
                        }
                    } else {
                        int i38 = 0;
                        zh.a aVar4 = null;
                        int i39 = 3;
                        boolean z11 = false;
                        int i40 = 0;
                        while (i38 <= 32) {
                            if (i38 <= i39) {
                                z11 = true;
                            }
                            if (z11) {
                                i14 = i38 + 1;
                            } else {
                                i14 = i38;
                            }
                            if (z11) {
                                i15 = 88;
                            } else {
                                i15 = 112;
                            }
                            int i41 = (i15 + (i14 << 4)) * i14;
                            if (i35 <= i41) {
                                if (aVar4 == null || i40 != iArr2[i14]) {
                                    i40 = iArr2[i14];
                                    aVar4 = a7.g.O(i40, aVar3);
                                }
                                int i42 = i41 - (i41 % i40);
                                if ((!z11 || aVar4.f38383b <= (i40 << 6)) && aVar4.f38383b + a10 <= i42) {
                                    z10 = z11;
                                    i16 = i40;
                                    aVar2 = aVar4;
                                    i17 = i14;
                                    i18 = i41;
                                }
                            }
                            i38++;
                            z11 = false;
                            i39 = 3;
                        }
                        throw new IllegalArgumentException("Data too large for an Aztec code");
                    }
                    zh.a J2 = a7.g.J(i18, i16, aVar2);
                    int i43 = aVar2.f38383b / i16;
                    zh.a aVar5 = new zh.a();
                    if (z10) {
                        aVar5.c(i17 - 1, 2);
                        aVar5.c(i43 - 1, 6);
                        J = a7.g.J(28, 4, aVar5);
                    } else {
                        aVar5.c(i17 - 1, 5);
                        aVar5.c(i43 - 1, 11);
                        J = a7.g.J(40, 4, aVar5);
                    }
                    if (!z10) {
                        i34 = 14;
                    }
                    int i44 = i34 + (i17 << 2);
                    int[] iArr3 = new int[i44];
                    if (z10) {
                        for (int i45 = 0; i45 < i44; i45++) {
                            iArr3[i45] = i45;
                        }
                        i19 = i44;
                    } else {
                        int i46 = i44 / 2;
                        i19 = (((i46 - 1) / 15) * 2) + i44 + 1;
                        int i47 = i19 / 2;
                        for (int i48 = 0; i48 < i46; i48++) {
                            iArr3[(i46 - i48) - 1] = (i47 - r10) - 1;
                            iArr3[i46 + i48] = (i48 / 15) + i48 + i47 + 1;
                        }
                    }
                    zh.b bVar = new zh.b(i19, i19);
                    int i49 = 0;
                    for (int i50 = 0; i50 < i17; i50++) {
                        int i51 = (i17 - i50) << 2;
                        if (z10) {
                            i20 = 9;
                        } else {
                            i20 = 12;
                        }
                        int i52 = i51 + i20;
                        for (int i53 = 0; i53 < i52; i53++) {
                            int i54 = i53 << 1;
                            for (int i55 = 0; i55 < 2; i55++) {
                                if (J2.e(i49 + i54 + i55)) {
                                    int i56 = i50 << 1;
                                    bVar.g(iArr3[i56 + i55], iArr3[i56 + i53]);
                                }
                                if (J2.e((i52 << 1) + i49 + i54 + i55)) {
                                    int i57 = i50 << 1;
                                    bVar.g(iArr3[i57 + i53], iArr3[((i44 - 1) - i57) - i55]);
                                }
                                if (J2.e((i52 << 2) + i49 + i54 + i55)) {
                                    int i58 = (i44 - 1) - (i50 << 1);
                                    bVar.g(iArr3[i58 - i55], iArr3[i58 - i53]);
                                }
                                if (J2.e((i52 * 6) + i49 + i54 + i55)) {
                                    int i59 = i50 << 1;
                                    bVar.g(iArr3[((i44 - 1) - i59) - i53], iArr3[i59 + i55]);
                                }
                            }
                        }
                        i49 += i52 << 3;
                    }
                    int i60 = i19 / 2;
                    if (z10) {
                        for (int i61 = 0; i61 < 7; i61++) {
                            int i62 = (i60 - 3) + i61;
                            if (J.e(i61)) {
                                bVar.g(i62, i60 - 5);
                            }
                            if (J.e(i61 + 7)) {
                                bVar.g(i60 + 5, i62);
                            }
                            if (J.e(20 - i61)) {
                                bVar.g(i62, i60 + 5);
                            }
                            if (J.e(27 - i61)) {
                                bVar.g(i60 - 5, i62);
                            }
                        }
                    } else {
                        for (int i63 = 0; i63 < 10; i63++) {
                            int i64 = (i63 / 5) + (i60 - 5) + i63;
                            if (J.e(i63)) {
                                bVar.g(i64, i60 - 7);
                            }
                            if (J.e(i63 + 10)) {
                                bVar.g(i60 + 7, i64);
                            }
                            if (J.e(29 - i63)) {
                                bVar.g(i64, i60 + 7);
                            }
                            if (J.e(39 - i63)) {
                                bVar.g(i60 - 7, i64);
                            }
                        }
                    }
                    if (z10) {
                        a7.g.G(bVar, i60, 5);
                    } else {
                        a7.g.G(bVar, i60, 7);
                        int i65 = 0;
                        int i66 = 0;
                        while (i65 < (i44 / 2) - 1) {
                            for (int i67 = i60 & 1; i67 < i19; i67 += 2) {
                                int i68 = i60 - i66;
                                bVar.g(i68, i67);
                                int i69 = i60 + i66;
                                bVar.g(i69, i67);
                                bVar.g(i67, i68);
                                bVar.g(i67, i69);
                            }
                            i65 += 15;
                            i66 += 16;
                        }
                    }
                    int i70 = bVar.f38384a;
                    int max = Math.max(i10, i70);
                    int i71 = bVar.f38385b;
                    int max2 = Math.max(i11, i71);
                    int min = Math.min(max / i70, max2 / i71);
                    int i72 = (max - (i70 * min)) / 2;
                    int i73 = (max2 - (i71 * min)) / 2;
                    zh.b bVar2 = new zh.b(max, max2);
                    int i74 = 0;
                    while (i74 < i71) {
                        int i75 = 0;
                        int i76 = i72;
                        while (i75 < i70) {
                            if (bVar.c(i75, i74)) {
                                bVar2.i(i76, i73, min, min);
                            }
                            i75++;
                            i76 += min;
                        }
                        i74++;
                        i73 += min;
                    }
                    return bVar2;
                }
                throw new IllegalArgumentException("Can only encode AZTEC, but got ".concat(String.valueOf(aVar)));
            }
        }
        i12 = 0;
        if (aVar != sh.a.AZTEC) {
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task task) {
        String str;
        if (task.isSuccessful()) {
            return Tasks.forResult(null);
        }
        Exception exception = task.getException();
        if (exception != null) {
            str = exception.getMessage();
        } else {
            str = "";
        }
        return Tasks.forException(new FirebaseAuthException("INTERNAL_ERROR", zzag.zzb(str)));
    }

    @Override // yb.j0
    public final Object zza() {
        switch (this.f25540a) {
            case 2:
                List<k0<?>> list = b0.f36778a;
                return Boolean.valueOf(zzpn.zzf());
            case 3:
                List<k0<?>> list2 = b0.f36778a;
                return Integer.valueOf((int) zzng.zzae());
            case 4:
                List<k0<?>> list3 = b0.f36778a;
                return Boolean.valueOf(zznx.zzc());
            case 5:
                List<k0<?>> list4 = b0.f36778a;
                return Boolean.valueOf(zzod.zza());
            case 6:
                List<k0<?>> list5 = b0.f36778a;
                return Boolean.valueOf(zznr.zzb());
            case 7:
                List<k0<?>> list6 = b0.f36778a;
                return Boolean.valueOf(zznm.zzb());
            case 8:
                List<k0<?>> list7 = b0.f36778a;
                return Integer.valueOf((int) zzng.zzak());
            case 9:
                List<k0<?>> list8 = b0.f36778a;
                return Long.valueOf(zzng.zzaq());
            case 10:
                List<k0<?>> list9 = b0.f36778a;
                return Long.valueOf(zzng.zzu());
            case 11:
                List<k0<?>> list10 = b0.f36778a;
                return Long.valueOf(zzng.zzr());
            case 12:
                List<k0<?>> list11 = b0.f36778a;
                return Long.valueOf(zzng.zzt());
            case 13:
                List<k0<?>> list12 = b0.f36778a;
                return Integer.valueOf((int) zzng.zzh());
            case 14:
                List<k0<?>> list13 = b0.f36778a;
                return Long.valueOf(zzph.zzb());
            case 15:
                List<k0<?>> list14 = b0.f36778a;
                return Integer.valueOf((int) zzng.zzc());
            case 16:
                List<k0<?>> list15 = b0.f36778a;
                return zzng.zzas();
            case 17:
                List<k0<?>> list16 = b0.f36778a;
                return Long.valueOf(zzng.zzf());
            case 18:
                List<k0<?>> list17 = b0.f36778a;
                return Integer.valueOf((int) zzng.zzp());
            case 19:
                List<k0<?>> list18 = b0.f36778a;
                return Boolean.valueOf(zzng.zzbd());
            case 20:
                List<k0<?>> list19 = b0.f36778a;
                return Boolean.valueOf(zzoe.zzb());
            case 21:
                List<k0<?>> list20 = b0.f36778a;
                return Integer.valueOf((int) zzng.zzaf());
            case 22:
                List<k0<?>> list21 = b0.f36778a;
                return Boolean.valueOf(zzpo.zzb());
            case 23:
                List<k0<?>> list22 = b0.f36778a;
                return Boolean.valueOf(zzpu.zzb());
            default:
                return Boolean.valueOf(zzow.zzc());
        }
    }

    public /* synthetic */ d(int i10) {
        this.f25540a = i10;
    }

    public /* synthetic */ d(int i10, int i11) {
        this.f25540a = i10;
    }
}
