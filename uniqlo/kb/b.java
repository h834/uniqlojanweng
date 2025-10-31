package kb;

import android.os.Parcel;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import kb.a;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public abstract class b extends a implements gb.c {
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!getClass().isInstance(obj)) {
            return false;
        }
        a aVar = (a) obj;
        for (a.C0272a<?, ?> c0272a : getFieldMappings().values()) {
            if (isFieldSet(c0272a)) {
                if (!aVar.isFieldSet(c0272a) || !p.a(getFieldValue(c0272a), aVar.getFieldValue(c0272a))) {
                    return false;
                }
            } else if (aVar.isFieldSet(c0272a)) {
                return false;
            }
        }
        return true;
    }

    @Override // kb.a
    public Object getValueObject(@NonNull String str) {
        return null;
    }

    public int hashCode() {
        int i10 = 0;
        for (a.C0272a<?, ?> c0272a : getFieldMappings().values()) {
            if (isFieldSet(c0272a)) {
                Object fieldValue = getFieldValue(c0272a);
                r.j(fieldValue);
                i10 = (i10 * 31) + fieldValue.hashCode();
            }
        }
        return i10;
    }

    @Override // kb.a
    public boolean isPrimitiveFieldSet(@NonNull String str) {
        return false;
    }

    @NonNull
    public byte[] toByteArray() {
        Parcel obtain = Parcel.obtain();
        writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }
}
