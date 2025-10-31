package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import androidx.versionedparcelable.VersionedParcel;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f3031a = versionedParcel.j(iconCompat.f3031a, 1);
        byte[] bArr = iconCompat.f3033c;
        if (versionedParcel.h(2)) {
            bArr = versionedParcel.f();
        }
        iconCompat.f3033c = bArr;
        iconCompat.f3034d = versionedParcel.l(iconCompat.f3034d, 3);
        iconCompat.f3035e = versionedParcel.j(iconCompat.f3035e, 4);
        iconCompat.f3036f = versionedParcel.j(iconCompat.f3036f, 5);
        iconCompat.f3037g = (ColorStateList) versionedParcel.l(iconCompat.f3037g, 6);
        String str = iconCompat.f3038i;
        if (versionedParcel.h(7)) {
            str = versionedParcel.m();
        }
        iconCompat.f3038i = str;
        String str2 = iconCompat.f3039j;
        if (versionedParcel.h(8)) {
            str2 = versionedParcel.m();
        }
        iconCompat.f3039j = str2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.f3038i);
        switch (iconCompat.f3031a) {
            case -1:
                Parcelable parcelable = iconCompat.f3034d;
                if (parcelable != null) {
                    iconCompat.f3032b = parcelable;
                    return iconCompat;
                }
                throw new IllegalArgumentException("Invalid icon");
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f3034d;
                if (parcelable2 != null) {
                    iconCompat.f3032b = parcelable2;
                } else {
                    byte[] bArr2 = iconCompat.f3033c;
                    iconCompat.f3032b = bArr2;
                    iconCompat.f3031a = 3;
                    iconCompat.f3035e = 0;
                    iconCompat.f3036f = bArr2.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str3 = new String(iconCompat.f3033c, Charset.forName("UTF-16"));
                iconCompat.f3032b = str3;
                if (iconCompat.f3031a == 2 && iconCompat.f3039j == null) {
                    iconCompat.f3039j = str3.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f3032b = iconCompat.f3033c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.getClass();
        iconCompat.f3038i = iconCompat.h.name();
        switch (iconCompat.f3031a) {
            case -1:
                iconCompat.f3034d = (Parcelable) iconCompat.f3032b;
                break;
            case 1:
            case 5:
                iconCompat.f3034d = (Parcelable) iconCompat.f3032b;
                break;
            case 2:
                iconCompat.f3033c = ((String) iconCompat.f3032b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f3033c = (byte[]) iconCompat.f3032b;
                break;
            case 4:
            case 6:
                iconCompat.f3033c = iconCompat.f3032b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i10 = iconCompat.f3031a;
        if (-1 != i10) {
            versionedParcel.t(i10, 1);
        }
        byte[] bArr = iconCompat.f3033c;
        if (bArr != null) {
            versionedParcel.o(2);
            versionedParcel.q(bArr);
        }
        Parcelable parcelable = iconCompat.f3034d;
        if (parcelable != null) {
            versionedParcel.o(3);
            versionedParcel.u(parcelable);
        }
        int i11 = iconCompat.f3035e;
        if (i11 != 0) {
            versionedParcel.t(i11, 4);
        }
        int i12 = iconCompat.f3036f;
        if (i12 != 0) {
            versionedParcel.t(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f3037g;
        if (colorStateList != null) {
            versionedParcel.o(6);
            versionedParcel.u(colorStateList);
        }
        String str = iconCompat.f3038i;
        if (str != null) {
            versionedParcel.o(7);
            versionedParcel.v(str);
        }
        String str2 = iconCompat.f3039j;
        if (str2 != null) {
            versionedParcel.o(8);
            versionedParcel.v(str2);
        }
    }
}
