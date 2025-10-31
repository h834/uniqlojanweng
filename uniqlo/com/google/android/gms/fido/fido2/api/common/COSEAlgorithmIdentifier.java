package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.r;
import java.util.Arrays;
import tb.p;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class COSEAlgorithmIdentifier implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<COSEAlgorithmIdentifier> CREATOR = new k();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final a f8827a;

    /* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
    /* loaded from: classes.dex */
    public static class UnsupportedAlgorithmIdentifierException extends Exception {
        public UnsupportedAlgorithmIdentifierException(int i10) {
            super(androidx.activity.b.c("Algorithm with COSE value ", i10, " not supported"));
        }
    }

    public COSEAlgorithmIdentifier(@NonNull a aVar) {
        r.j(aVar);
        this.f8827a = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static COSEAlgorithmIdentifier a(int i10) {
        p pVar;
        if (i10 == p.LEGACY_RS1.getAlgoValue()) {
            pVar = p.RS1;
        } else {
            p[] values = p.values();
            int length = values.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    p pVar2 = values[i11];
                    if (pVar2.getAlgoValue() == i10) {
                        pVar = pVar2;
                        break;
                    }
                    i11++;
                } else {
                    for (p pVar3 : tb.i.values()) {
                        if (pVar3.getAlgoValue() == i10) {
                            pVar = pVar3;
                        }
                    }
                    throw new UnsupportedAlgorithmIdentifierException(i10);
                }
            }
        }
        return new COSEAlgorithmIdentifier(pVar);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@NonNull Object obj) {
        if (!(obj instanceof COSEAlgorithmIdentifier) || this.f8827a.getAlgoValue() != ((COSEAlgorithmIdentifier) obj).f8827a.getAlgoValue()) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8827a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeInt(this.f8827a.getAlgoValue());
    }
}
