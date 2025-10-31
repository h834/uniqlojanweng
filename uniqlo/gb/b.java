package gb;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class b {
    public static void a(@NonNull Parcel parcel, int i10, boolean z10) {
        parcel.writeInt(i10 | 262144);
        parcel.writeInt(z10 ? 1 : 0);
    }

    public static void b(@NonNull Parcel parcel, int i10, @NonNull Boolean bool) {
        if (bool == null) {
            return;
        }
        parcel.writeInt(i10 | 262144);
        parcel.writeInt(bool.booleanValue() ? 1 : 0);
    }

    public static void c(@NonNull Parcel parcel, int i10, @NonNull Bundle bundle, boolean z10) {
        if (bundle == null) {
            if (z10) {
                parcel.writeInt(i10 | 0);
            }
        } else {
            int r10 = r(i10, parcel);
            parcel.writeBundle(bundle);
            s(r10, parcel);
        }
    }

    public static void d(@NonNull Parcel parcel, int i10, @NonNull byte[] bArr, boolean z10) {
        if (bArr == null) {
            if (z10) {
                parcel.writeInt(i10 | 0);
            }
        } else {
            int r10 = r(i10, parcel);
            parcel.writeByteArray(bArr);
            s(r10, parcel);
        }
    }

    public static void e(@NonNull Parcel parcel, int i10, @NonNull Double d5) {
        if (d5 == null) {
            return;
        }
        parcel.writeInt(i10 | 524288);
        parcel.writeDouble(d5.doubleValue());
    }

    public static void f(@NonNull Parcel parcel, int i10, @NonNull IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int r10 = r(i10, parcel);
        parcel.writeStrongBinder(iBinder);
        s(r10, parcel);
    }

    public static void g(@NonNull Parcel parcel, int i10, int i11) {
        parcel.writeInt(i10 | 262144);
        parcel.writeInt(i11);
    }

    public static void h(@NonNull Parcel parcel, int i10, @NonNull int[] iArr, boolean z10) {
        if (iArr == null) {
            if (z10) {
                parcel.writeInt(i10 | 0);
            }
        } else {
            int r10 = r(i10, parcel);
            parcel.writeIntArray(iArr);
            s(r10, parcel);
        }
    }

    public static void i(@NonNull Parcel parcel, int i10, @NonNull Integer num) {
        if (num == null) {
            return;
        }
        parcel.writeInt(i10 | 262144);
        parcel.writeInt(num.intValue());
    }

    public static void j(@NonNull Parcel parcel, int i10, long j10) {
        parcel.writeInt(i10 | 524288);
        parcel.writeLong(j10);
    }

    public static void k(@NonNull Parcel parcel, int i10, @NonNull Long l10) {
        if (l10 == null) {
            return;
        }
        parcel.writeInt(i10 | 524288);
        parcel.writeLong(l10.longValue());
    }

    public static void l(@NonNull Parcel parcel, int i10, @NonNull Parcelable parcelable, int i11, boolean z10) {
        if (parcelable == null) {
            if (z10) {
                parcel.writeInt(i10 | 0);
            }
        } else {
            int r10 = r(i10, parcel);
            parcelable.writeToParcel(parcel, i11);
            s(r10, parcel);
        }
    }

    public static void m(@NonNull Parcel parcel, int i10, @NonNull String str, boolean z10) {
        if (str == null) {
            if (z10) {
                parcel.writeInt(i10 | 0);
            }
        } else {
            int r10 = r(i10, parcel);
            parcel.writeString(str);
            s(r10, parcel);
        }
    }

    public static void n(@NonNull Parcel parcel, int i10, @NonNull String[] strArr, boolean z10) {
        if (strArr == null) {
            if (z10) {
                parcel.writeInt(i10 | 0);
            }
        } else {
            int r10 = r(i10, parcel);
            parcel.writeStringArray(strArr);
            s(r10, parcel);
        }
    }

    public static void o(@NonNull Parcel parcel, int i10, @NonNull List list) {
        if (list == null) {
            return;
        }
        int r10 = r(i10, parcel);
        parcel.writeStringList(list);
        s(r10, parcel);
    }

    public static void p(@NonNull Parcel parcel, int i10, @NonNull Parcelable[] parcelableArr, int i11) {
        if (parcelableArr == null) {
            return;
        }
        int r10 = r(i10, parcel);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                t(parcel, parcelable, i11);
            }
        }
        s(r10, parcel);
    }

    public static <T extends Parcelable> void q(@NonNull Parcel parcel, int i10, @NonNull List<T> list, boolean z10) {
        if (list == null) {
            if (z10) {
                parcel.writeInt(i10 | 0);
                return;
            }
            return;
        }
        int r10 = r(i10, parcel);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            T t7 = list.get(i11);
            if (t7 == null) {
                parcel.writeInt(0);
            } else {
                t(parcel, t7, 0);
            }
        }
        s(r10, parcel);
    }

    public static int r(int i10, Parcel parcel) {
        parcel.writeInt(i10 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void s(int i10, Parcel parcel) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i10 - 4);
        parcel.writeInt(dataPosition - i10);
        parcel.setDataPosition(dataPosition);
    }

    public static void t(Parcel parcel, Parcelable parcelable, int i10) {
        int dataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int dataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i10);
        int dataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(dataPosition);
        parcel.writeInt(dataPosition3 - dataPosition2);
        parcel.setDataPosition(dataPosition3);
    }
}
