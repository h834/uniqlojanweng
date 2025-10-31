package ya;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.CredentialPickerConfig;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        CredentialPickerConfig credentialPickerConfig = null;
        String[] strArr = null;
        String str = null;
        String str2 = null;
        int i10 = 0;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            char c10 = (char) readInt;
            if (c10 != 1000) {
                switch (c10) {
                    case 1:
                        credentialPickerConfig = (CredentialPickerConfig) SafeParcelReader.e(parcel, readInt, CredentialPickerConfig.CREATOR);
                        break;
                    case 2:
                        z10 = SafeParcelReader.l(readInt, parcel);
                        break;
                    case 3:
                        z11 = SafeParcelReader.l(readInt, parcel);
                        break;
                    case 4:
                        strArr = SafeParcelReader.g(readInt, parcel);
                        break;
                    case 5:
                        z12 = SafeParcelReader.l(readInt, parcel);
                        break;
                    case 6:
                        str = SafeParcelReader.f(readInt, parcel);
                        break;
                    case 7:
                        str2 = SafeParcelReader.f(readInt, parcel);
                        break;
                    default:
                        SafeParcelReader.w(readInt, parcel);
                        break;
                }
            } else {
                i10 = SafeParcelReader.r(readInt, parcel);
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new HintRequest(i10, credentialPickerConfig, z10, z11, strArr, z12, str, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new HintRequest[i10];
    }
}
