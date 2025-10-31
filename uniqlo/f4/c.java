package f4;

import android.content.res.Resources;
import android.text.TextUtils;
import com.uniqlo.sg.catalogue.R;
import d2.y;
import java.util.Locale;

/* compiled from: DefaultTrackNameProvider.java */
/* loaded from: classes.dex */
public final class c implements t {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f13501a;

    public c(Resources resources) {
        resources.getClass();
        this.f13501a = resources;
    }

    @Override // f4.t
    public final String a(androidx.media3.common.i iVar) {
        String c10;
        int i10 = a2.n.i(iVar.f3973t);
        int i11 = iVar.G;
        int i12 = iVar.f3978z;
        int i13 = iVar.f3977y;
        if (i10 == -1) {
            String str = iVar.f3970q;
            if (a2.n.j(str) == null) {
                if (a2.n.b(str) == null) {
                    if (i13 == -1 && i12 == -1) {
                        if (i11 == -1 && iVar.H == -1) {
                            i10 = -1;
                        }
                    }
                }
                i10 = 1;
            }
            i10 = 2;
        }
        String str2 = "";
        Resources resources = this.f13501a;
        if (i10 == 2) {
            String[] strArr = new String[3];
            strArr[0] = d(iVar);
            if (i13 != -1 && i12 != -1) {
                str2 = resources.getString(R.string.exo_track_resolution, Integer.valueOf(i13), Integer.valueOf(i12));
            }
            strArr[1] = str2;
            strArr[2] = b(iVar);
            c10 = e(strArr);
        } else if (i10 == 1) {
            String[] strArr2 = new String[3];
            strArr2[0] = c(iVar);
            if (i11 != -1 && i11 >= 1) {
                str2 = i11 != 1 ? i11 != 2 ? (i11 == 6 || i11 == 7) ? resources.getString(R.string.exo_track_surround_5_point_1) : i11 != 8 ? resources.getString(R.string.exo_track_surround) : resources.getString(R.string.exo_track_surround_7_point_1) : resources.getString(R.string.exo_track_stereo) : resources.getString(R.string.exo_track_mono);
            }
            strArr2[1] = str2;
            strArr2[2] = b(iVar);
            c10 = e(strArr2);
        } else {
            c10 = c(iVar);
        }
        if (c10.length() == 0) {
            return resources.getString(R.string.exo_track_unknown);
        }
        return c10;
    }

    public final String b(androidx.media3.common.i iVar) {
        int i10 = iVar.f3969p;
        if (i10 == -1) {
            return "";
        }
        return this.f13501a.getString(R.string.exo_track_bitrate, Float.valueOf(i10 / 1000000.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String c(androidx.media3.common.i iVar) {
        String str;
        String e10;
        Locale locale;
        Locale locale2;
        String[] strArr = new String[2];
        String str2 = iVar.f3964c;
        String str3 = "";
        if (!TextUtils.isEmpty(str2) && !"und".equals(str2)) {
            int i10 = y.f11361a;
            if (i10 >= 21) {
                locale = Locale.forLanguageTag(str2);
            } else {
                locale = new Locale(str2);
            }
            if (i10 >= 24) {
                locale2 = Locale.getDefault(Locale.Category.DISPLAY);
            } else {
                locale2 = Locale.getDefault();
            }
            str = locale.getDisplayName(locale2);
            if (!TextUtils.isEmpty(str)) {
                try {
                    int offsetByCodePoints = str.offsetByCodePoints(0, 1);
                    str = str.substring(0, offsetByCodePoints).toUpperCase(locale2) + str.substring(offsetByCodePoints);
                } catch (IndexOutOfBoundsException unused) {
                }
                strArr[0] = str;
                strArr[1] = d(iVar);
                e10 = e(strArr);
                if (!TextUtils.isEmpty(e10)) {
                    String str4 = iVar.f3963b;
                    if (!TextUtils.isEmpty(str4)) {
                        str3 = str4;
                    }
                    return str3;
                }
                return e10;
            }
        }
        str = "";
        strArr[0] = str;
        strArr[1] = d(iVar);
        e10 = e(strArr);
        if (!TextUtils.isEmpty(e10)) {
        }
    }

    public final String d(androidx.media3.common.i iVar) {
        String str;
        int i10 = iVar.f3966e & 2;
        Resources resources = this.f13501a;
        if (i10 != 0) {
            str = resources.getString(R.string.exo_track_role_alternate);
        } else {
            str = "";
        }
        int i11 = iVar.f3966e;
        if ((i11 & 4) != 0) {
            str = e(str, resources.getString(R.string.exo_track_role_supplementary));
        }
        if ((i11 & 8) != 0) {
            str = e(str, resources.getString(R.string.exo_track_role_commentary));
        }
        if ((i11 & 1088) != 0) {
            return e(str, resources.getString(R.string.exo_track_role_closed_captions));
        }
        return str;
    }

    public final String e(String... strArr) {
        String str = "";
        for (String str2 : strArr) {
            if (str2.length() > 0) {
                if (TextUtils.isEmpty(str)) {
                    str = str2;
                } else {
                    str = this.f13501a.getString(R.string.exo_item_list, str, str2);
                }
            }
        }
        return str;
    }
}
