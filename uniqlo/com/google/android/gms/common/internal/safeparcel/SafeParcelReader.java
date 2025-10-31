package com.google.android.gms.common.internal.safeparcel;

import a0.a;
import ag.x;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.b;
import androidx.annotation.NonNull;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class SafeParcelReader {

    /* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    /* loaded from: classes.dex */
    public static class ParseException extends RuntimeException {
        public ParseException(@NonNull String str, @NonNull Parcel parcel) {
            super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
        }
    }

    @NonNull
    public static BigDecimal a(int i10, @NonNull Parcel parcel) {
        int v4 = v(i10, parcel);
        int dataPosition = parcel.dataPosition();
        if (v4 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        int readInt = parcel.readInt();
        parcel.setDataPosition(dataPosition + v4);
        return new BigDecimal(new BigInteger(createByteArray), readInt);
    }

    @NonNull
    public static Bundle b(int i10, @NonNull Parcel parcel) {
        int v4 = v(i10, parcel);
        int dataPosition = parcel.dataPosition();
        if (v4 == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + v4);
        return readBundle;
    }

    @NonNull
    public static byte[] c(int i10, @NonNull Parcel parcel) {
        int v4 = v(i10, parcel);
        int dataPosition = parcel.dataPosition();
        if (v4 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + v4);
        return createByteArray;
    }

    @NonNull
    public static int[] d(int i10, @NonNull Parcel parcel) {
        int v4 = v(i10, parcel);
        int dataPosition = parcel.dataPosition();
        if (v4 == 0) {
            return null;
        }
        int[] createIntArray = parcel.createIntArray();
        parcel.setDataPosition(dataPosition + v4);
        return createIntArray;
    }

    @NonNull
    public static <T extends Parcelable> T e(@NonNull Parcel parcel, int i10, @NonNull Parcelable.Creator<T> creator) {
        int v4 = v(i10, parcel);
        int dataPosition = parcel.dataPosition();
        if (v4 == 0) {
            return null;
        }
        T createFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + v4);
        return createFromParcel;
    }

    @NonNull
    public static String f(int i10, @NonNull Parcel parcel) {
        int v4 = v(i10, parcel);
        int dataPosition = parcel.dataPosition();
        if (v4 == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + v4);
        return readString;
    }

    @NonNull
    public static String[] g(int i10, @NonNull Parcel parcel) {
        int v4 = v(i10, parcel);
        int dataPosition = parcel.dataPosition();
        if (v4 == 0) {
            return null;
        }
        String[] createStringArray = parcel.createStringArray();
        parcel.setDataPosition(dataPosition + v4);
        return createStringArray;
    }

    @NonNull
    public static ArrayList h(int i10, @NonNull Parcel parcel) {
        int v4 = v(i10, parcel);
        int dataPosition = parcel.dataPosition();
        if (v4 == 0) {
            return null;
        }
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(dataPosition + v4);
        return createStringArrayList;
    }

    @NonNull
    public static <T> T[] i(@NonNull Parcel parcel, int i10, @NonNull Parcelable.Creator<T> creator) {
        int v4 = v(i10, parcel);
        int dataPosition = parcel.dataPosition();
        if (v4 == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + v4);
        return tArr;
    }

    @NonNull
    public static <T> ArrayList<T> j(@NonNull Parcel parcel, int i10, @NonNull Parcelable.Creator<T> creator) {
        int v4 = v(i10, parcel);
        int dataPosition = parcel.dataPosition();
        if (v4 == 0) {
            return null;
        }
        ArrayList<T> createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + v4);
        return createTypedArrayList;
    }

    public static void k(int i10, @NonNull Parcel parcel) {
        if (parcel.dataPosition() == i10) {
        } else {
            throw new ParseException(x.f("Overread allowed size end=", i10), parcel);
        }
    }

    public static boolean l(int i10, @NonNull Parcel parcel) {
        z(parcel, i10, 4);
        if (parcel.readInt() != 0) {
            return true;
        }
        return false;
    }

    @NonNull
    public static Boolean m(int i10, @NonNull Parcel parcel) {
        boolean z10;
        int v4 = v(i10, parcel);
        if (v4 == 0) {
            return null;
        }
        y(parcel, v4, 4);
        if (parcel.readInt() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    public static double n(int i10, @NonNull Parcel parcel) {
        z(parcel, i10, 8);
        return parcel.readDouble();
    }

    @NonNull
    public static Double o(int i10, @NonNull Parcel parcel) {
        int v4 = v(i10, parcel);
        if (v4 == 0) {
            return null;
        }
        y(parcel, v4, 8);
        return Double.valueOf(parcel.readDouble());
    }

    @NonNull
    public static Float p(int i10, @NonNull Parcel parcel) {
        int v4 = v(i10, parcel);
        if (v4 == 0) {
            return null;
        }
        y(parcel, v4, 4);
        return Float.valueOf(parcel.readFloat());
    }

    @NonNull
    public static IBinder q(int i10, @NonNull Parcel parcel) {
        int v4 = v(i10, parcel);
        int dataPosition = parcel.dataPosition();
        if (v4 == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + v4);
        return readStrongBinder;
    }

    public static int r(int i10, @NonNull Parcel parcel) {
        z(parcel, i10, 4);
        return parcel.readInt();
    }

    @NonNull
    public static Integer s(int i10, @NonNull Parcel parcel) {
        int v4 = v(i10, parcel);
        if (v4 == 0) {
            return null;
        }
        y(parcel, v4, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static long t(int i10, @NonNull Parcel parcel) {
        z(parcel, i10, 8);
        return parcel.readLong();
    }

    @NonNull
    public static Long u(int i10, @NonNull Parcel parcel) {
        int v4 = v(i10, parcel);
        if (v4 == 0) {
            return null;
        }
        y(parcel, v4, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static int v(int i10, @NonNull Parcel parcel) {
        if ((i10 & (-65536)) != -65536) {
            return (char) (i10 >> 16);
        }
        return parcel.readInt();
    }

    public static void w(int i10, @NonNull Parcel parcel) {
        parcel.setDataPosition(parcel.dataPosition() + v(i10, parcel));
    }

    public static int x(@NonNull Parcel parcel) {
        int readInt = parcel.readInt();
        int v4 = v(readInt, parcel);
        char c10 = (char) readInt;
        int dataPosition = parcel.dataPosition();
        if (c10 == 20293) {
            int i10 = v4 + dataPosition;
            if (i10 >= dataPosition && i10 <= parcel.dataSize()) {
                return i10;
            }
            throw new ParseException(a.j("Size read is invalid start=", dataPosition, " end=", i10), parcel);
        }
        throw new ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(readInt))), parcel);
    }

    public static void y(Parcel parcel, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        throw new ParseException(a.n(b.j("Expected size ", i11, " got ", i10, " (0x"), Integer.toHexString(i10), ")"), parcel);
    }

    public static void z(Parcel parcel, int i10, int i11) {
        int v4 = v(i10, parcel);
        if (v4 == i11) {
            return;
        }
        throw new ParseException(a.n(b.j("Expected size ", i11, " got ", v4, " (0x"), Integer.toHexString(v4), ")"), parcel);
    }
}
