package yb;

import com.google.zxing.NotFoundException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.1.2 */
/* loaded from: classes.dex */
public final class d3 {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f36903a = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "last_advertising_id_reset", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", "session_id"};

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f36904b = {"_ln", "_fot", "_fvt", "_ldl", "_id", "_lair", "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};

    /* JADX WARN: Code restructure failed: missing block: B:45:0x009d, code lost:
    
        r6 = r1 - 2;
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a0, code lost:
    
        if (r6 < 0) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a2, code lost:
    
        if (r8 == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a4, code lost:
    
        r8 = (int) r5[r6];
        r11 = r6 + 1;
        r12 = (int) r5[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ac, code lost:
    
        if (r8 < (-1)) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ae, code lost:
    
        if (r8 > r9) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b0, code lost:
    
        if (r12 < (-1)) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b2, code lost:
    
        if (r12 > r15) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b4, code lost:
    
        if (r8 != (-1)) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b6, code lost:
    
        r5[r6] = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c0, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c3, code lost:
    
        if (r12 != (-1)) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c5, code lost:
    
        r5[r11] = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00cf, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d0, code lost:
    
        r6 = r6 - 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c8, code lost:
    
        if (r12 != r15) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ca, code lost:
    
        r5[r11] = r15 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b9, code lost:
    
        if (r8 != r9) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00bb, code lost:
    
        r5[r6] = r9 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00c2, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d5, code lost:
    
        throw com.google.zxing.NotFoundException.f10502c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00d6, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00d7, code lost:
    
        if (r6 >= r1) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00e5, code lost:
    
        if (r17.c((int) r5[r6], (int) r5[r6 + 1]) == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00e7, code lost:
    
        r4.g(r6 / 2, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00ec, code lost:
    
        r6 = r6 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00f1, code lost:
    
        throw com.google.zxing.NotFoundException.f10502c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00f2, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zh.b a(zh.b bVar, int i10, int i11, zh.g gVar) {
        if (i10 > 0 && i11 > 0) {
            zh.b bVar2 = new zh.b(i10, i11);
            int i12 = i10 * 2;
            float[] fArr = new float[i12];
            int i13 = 0;
            loop0: while (i13 < i11) {
                float f10 = i13 + 0.5f;
                for (int i14 = 0; i14 < i12; i14 += 2) {
                    fArr[i14] = (i14 / 2) + 0.5f;
                    fArr[i14 + 1] = f10;
                }
                int i15 = i12 - 1;
                for (int i16 = 0; i16 < i15; i16 += 2) {
                    float f11 = fArr[i16];
                    int i17 = i16 + 1;
                    float f12 = fArr[i17];
                    float f13 = (gVar.f38407f * f12) + (gVar.f38404c * f11) + gVar.f38409i;
                    fArr[i16] = (((gVar.f38405d * f12) + (gVar.f38402a * f11)) + gVar.f38408g) / f13;
                    fArr[i17] = (((gVar.f38406e * f12) + (gVar.f38403b * f11)) + gVar.h) / f13;
                }
                int i18 = bVar.f38384a;
                boolean z10 = true;
                int i19 = 0;
                while (true) {
                    int i20 = bVar.f38385b;
                    if (i19 >= i15 || !z10) {
                        break;
                    }
                    int i21 = (int) fArr[i19];
                    int i22 = i19 + 1;
                    int i23 = (int) fArr[i22];
                    if (i21 < -1 || i21 > i18 || i23 < -1 || i23 > i20) {
                        break loop0;
                    }
                    if (i21 == -1) {
                        fArr[i19] = 0.0f;
                    } else if (i21 == i18) {
                        fArr[i19] = i18 - 1;
                    } else {
                        z10 = false;
                        if (i23 != -1) {
                            fArr[i22] = 0.0f;
                        } else if (i23 == i20) {
                            fArr[i22] = i20 - 1;
                        } else {
                            i19 += 2;
                        }
                        z10 = true;
                        i19 += 2;
                    }
                    z10 = true;
                    if (i23 != -1) {
                    }
                    z10 = true;
                    i19 += 2;
                }
                throw NotFoundException.f10502c;
            }
            return bVar2;
        }
        throw NotFoundException.f10502c;
    }
}
