package androidx.media3.exoplayer.offline;

import a2.o;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import d2.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public final String f4873a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f4874b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4875c;

    /* renamed from: d, reason: collision with root package name */
    public final List<o> f4876d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f4877e;

    /* renamed from: f, reason: collision with root package name */
    public final String f4878f;

    /* renamed from: i, reason: collision with root package name */
    public final byte[] f4879i;

    /* loaded from: classes.dex */
    public static class UnsupportedRequestException extends IOException {
    }

    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<DownloadRequest> {
        @Override // android.os.Parcelable.Creator
        public final DownloadRequest createFromParcel(Parcel parcel) {
            return new DownloadRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final DownloadRequest[] newArray(int i10) {
            return new DownloadRequest[i10];
        }
    }

    public DownloadRequest(Parcel parcel) {
        String readString = parcel.readString();
        int i10 = y.f11361a;
        this.f4873a = readString;
        this.f4874b = Uri.parse(parcel.readString());
        this.f4875c = parcel.readString();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i11 = 0; i11 < readInt; i11++) {
            arrayList.add((o) parcel.readParcelable(o.class.getClassLoader()));
        }
        this.f4876d = Collections.unmodifiableList(arrayList);
        this.f4877e = parcel.createByteArray();
        this.f4878f = parcel.readString();
        this.f4879i = parcel.createByteArray();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) obj;
        if (!this.f4873a.equals(downloadRequest.f4873a) || !this.f4874b.equals(downloadRequest.f4874b) || !y.a(this.f4875c, downloadRequest.f4875c) || !this.f4876d.equals(downloadRequest.f4876d) || !Arrays.equals(this.f4877e, downloadRequest.f4877e) || !y.a(this.f4878f, downloadRequest.f4878f) || !Arrays.equals(this.f4879i, downloadRequest.f4879i)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10;
        int hashCode = (this.f4874b.hashCode() + (this.f4873a.hashCode() * 31 * 31)) * 31;
        int i11 = 0;
        String str = this.f4875c;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int hashCode2 = (Arrays.hashCode(this.f4877e) + ((this.f4876d.hashCode() + ((hashCode + i10) * 31)) * 31)) * 31;
        String str2 = this.f4878f;
        if (str2 != null) {
            i11 = str2.hashCode();
        }
        return Arrays.hashCode(this.f4879i) + ((hashCode2 + i11) * 31);
    }

    public final String toString() {
        return this.f4875c + ":" + this.f4873a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f4873a);
        parcel.writeString(this.f4874b.toString());
        parcel.writeString(this.f4875c);
        List<o> list = this.f4876d;
        parcel.writeInt(list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            parcel.writeParcelable(list.get(i11), 0);
        }
        parcel.writeByteArray(this.f4877e);
        parcel.writeString(this.f4878f);
        parcel.writeByteArray(this.f4879i);
    }
}
