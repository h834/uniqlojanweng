package o3;

import androidx.media3.common.m;

/* compiled from: SpliceCommand.java */
/* loaded from: classes.dex */
public abstract class b implements m.b {
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "SCTE-35 splice command: type=".concat(getClass().getSimpleName());
    }
}
