package android.support.v4.media.session;

import a2.p;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public final int f1995a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1996b;

    /* renamed from: c, reason: collision with root package name */
    public final long f1997c;

    /* renamed from: d, reason: collision with root package name */
    public final float f1998d;

    /* renamed from: e, reason: collision with root package name */
    public final long f1999e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2000f;

    /* renamed from: i, reason: collision with root package name */
    public final CharSequence f2001i;

    /* renamed from: p, reason: collision with root package name */
    public final long f2002p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f2003q;

    /* renamed from: r, reason: collision with root package name */
    public final long f2004r;

    /* renamed from: s, reason: collision with root package name */
    public final Bundle f2005s;

    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<PlaybackStateCompat> {
        @Override // android.os.Parcelable.Creator
        public final PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final PlaybackStateCompat[] newArray(int i10) {
            return new PlaybackStateCompat[i10];
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public static void a(PlaybackState.Builder builder, PlaybackState.CustomAction customAction) {
            builder.addCustomAction(customAction);
        }

        public static PlaybackState.CustomAction b(PlaybackState.CustomAction.Builder builder) {
            return builder.build();
        }

        public static PlaybackState c(PlaybackState.Builder builder) {
            return builder.build();
        }

        public static PlaybackState.Builder d() {
            return new PlaybackState.Builder();
        }

        public static PlaybackState.CustomAction.Builder e(String str, CharSequence charSequence, int i10) {
            return new PlaybackState.CustomAction.Builder(str, charSequence, i10);
        }

        public static String f(PlaybackState.CustomAction customAction) {
            return customAction.getAction();
        }

        public static long g(PlaybackState playbackState) {
            return playbackState.getActions();
        }

        public static long h(PlaybackState playbackState) {
            return playbackState.getActiveQueueItemId();
        }

        public static long i(PlaybackState playbackState) {
            return playbackState.getBufferedPosition();
        }

        public static List<PlaybackState.CustomAction> j(PlaybackState playbackState) {
            return playbackState.getCustomActions();
        }

        public static CharSequence k(PlaybackState playbackState) {
            return playbackState.getErrorMessage();
        }

        public static Bundle l(PlaybackState.CustomAction customAction) {
            return customAction.getExtras();
        }

        public static int m(PlaybackState.CustomAction customAction) {
            return customAction.getIcon();
        }

        public static long n(PlaybackState playbackState) {
            return playbackState.getLastPositionUpdateTime();
        }

        public static CharSequence o(PlaybackState.CustomAction customAction) {
            return customAction.getName();
        }

        public static float p(PlaybackState playbackState) {
            return playbackState.getPlaybackSpeed();
        }

        public static long q(PlaybackState playbackState) {
            return playbackState.getPosition();
        }

        public static int r(PlaybackState playbackState) {
            return playbackState.getState();
        }

        public static void s(PlaybackState.Builder builder, long j10) {
            builder.setActions(j10);
        }

        public static void t(PlaybackState.Builder builder, long j10) {
            builder.setActiveQueueItemId(j10);
        }

        public static void u(PlaybackState.Builder builder, long j10) {
            builder.setBufferedPosition(j10);
        }

        public static void v(PlaybackState.Builder builder, CharSequence charSequence) {
            builder.setErrorMessage(charSequence);
        }

        public static void w(PlaybackState.CustomAction.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        public static void x(PlaybackState.Builder builder, int i10, long j10, float f10, long j11) {
            builder.setState(i10, j10, f10, j11);
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        public static Bundle a(PlaybackState playbackState) {
            return playbackState.getExtras();
        }

        public static void b(PlaybackState.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }
    }

    public PlaybackStateCompat(int i10, long j10, long j11, float f10, long j12, CharSequence charSequence, long j13, ArrayList arrayList, long j14, Bundle bundle) {
        this.f1995a = i10;
        this.f1996b = j10;
        this.f1997c = j11;
        this.f1998d = f10;
        this.f1999e = j12;
        this.f2000f = 0;
        this.f2001i = charSequence;
        this.f2002p = j13;
        this.f2003q = new ArrayList(arrayList);
        this.f2004r = j14;
        this.f2005s = bundle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlaybackState {state=");
        sb2.append(this.f1995a);
        sb2.append(", position=");
        sb2.append(this.f1996b);
        sb2.append(", buffered position=");
        sb2.append(this.f1997c);
        sb2.append(", speed=");
        sb2.append(this.f1998d);
        sb2.append(", updated=");
        sb2.append(this.f2002p);
        sb2.append(", actions=");
        sb2.append(this.f1999e);
        sb2.append(", error code=");
        sb2.append(this.f2000f);
        sb2.append(", error message=");
        sb2.append(this.f2001i);
        sb2.append(", custom actions=");
        sb2.append(this.f2003q);
        sb2.append(", active item id=");
        return p.j(sb2, this.f2004r, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f1995a);
        parcel.writeLong(this.f1996b);
        parcel.writeFloat(this.f1998d);
        parcel.writeLong(this.f2002p);
        parcel.writeLong(this.f1997c);
        parcel.writeLong(this.f1999e);
        TextUtils.writeToParcel(this.f2001i, parcel, i10);
        parcel.writeTypedList(this.f2003q);
        parcel.writeLong(this.f2004r);
        parcel.writeBundle(this.f2005s);
        parcel.writeInt(this.f2000f);
    }

    /* loaded from: classes.dex */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public final String f2006a;

        /* renamed from: b, reason: collision with root package name */
        public final CharSequence f2007b;

        /* renamed from: c, reason: collision with root package name */
        public final int f2008c;

        /* renamed from: d, reason: collision with root package name */
        public final Bundle f2009d;

        /* loaded from: classes.dex */
        public class a implements Parcelable.Creator<CustomAction> {
            @Override // android.os.Parcelable.Creator
            public final CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final CustomAction[] newArray(int i10) {
                return new CustomAction[i10];
            }
        }

        public CustomAction(String str, CharSequence charSequence, int i10, Bundle bundle) {
            this.f2006a = str;
            this.f2007b = charSequence;
            this.f2008c = i10;
            this.f2009d = bundle;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f2007b) + ", mIcon=" + this.f2008c + ", mExtras=" + this.f2009d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f2006a);
            TextUtils.writeToParcel(this.f2007b, parcel, i10);
            parcel.writeInt(this.f2008c);
            parcel.writeBundle(this.f2009d);
        }

        public CustomAction(Parcel parcel) {
            this.f2006a = parcel.readString();
            this.f2007b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f2008c = parcel.readInt();
            this.f2009d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f1995a = parcel.readInt();
        this.f1996b = parcel.readLong();
        this.f1998d = parcel.readFloat();
        this.f2002p = parcel.readLong();
        this.f1997c = parcel.readLong();
        this.f1999e = parcel.readLong();
        this.f2001i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f2003q = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f2004r = parcel.readLong();
        this.f2005s = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f2000f = parcel.readInt();
    }
}
