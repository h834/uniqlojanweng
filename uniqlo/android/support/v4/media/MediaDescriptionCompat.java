package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;

/* loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public final String f1965a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f1966b;

    /* renamed from: c, reason: collision with root package name */
    public final CharSequence f1967c;

    /* renamed from: d, reason: collision with root package name */
    public final CharSequence f1968d;

    /* renamed from: e, reason: collision with root package name */
    public final Bitmap f1969e;

    /* renamed from: f, reason: collision with root package name */
    public final Uri f1970f;

    /* renamed from: i, reason: collision with root package name */
    public final Bundle f1971i;

    /* renamed from: p, reason: collision with root package name */
    public final Uri f1972p;

    /* renamed from: q, reason: collision with root package name */
    public MediaDescription f1973q;

    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<MediaDescriptionCompat> {
        @Override // android.os.Parcelable.Creator
        public final MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final MediaDescriptionCompat[] newArray(int i10) {
            return new MediaDescriptionCompat[i10];
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public static MediaDescription a(MediaDescription.Builder builder) {
            return builder.build();
        }

        public static MediaDescription.Builder b() {
            return new MediaDescription.Builder();
        }

        public static CharSequence c(MediaDescription mediaDescription) {
            return mediaDescription.getDescription();
        }

        public static Bundle d(MediaDescription mediaDescription) {
            return mediaDescription.getExtras();
        }

        public static Bitmap e(MediaDescription mediaDescription) {
            return mediaDescription.getIconBitmap();
        }

        public static Uri f(MediaDescription mediaDescription) {
            return mediaDescription.getIconUri();
        }

        public static String g(MediaDescription mediaDescription) {
            return mediaDescription.getMediaId();
        }

        public static CharSequence h(MediaDescription mediaDescription) {
            return mediaDescription.getSubtitle();
        }

        public static CharSequence i(MediaDescription mediaDescription) {
            return mediaDescription.getTitle();
        }

        public static void j(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        public static void k(MediaDescription.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        public static void l(MediaDescription.Builder builder, Bitmap bitmap) {
            builder.setIconBitmap(bitmap);
        }

        public static void m(MediaDescription.Builder builder, Uri uri) {
            builder.setIconUri(uri);
        }

        public static void n(MediaDescription.Builder builder, String str) {
            builder.setMediaId(str);
        }

        public static void o(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        public static void p(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        public static Uri a(MediaDescription mediaDescription) {
            return mediaDescription.getMediaUri();
        }

        public static void b(MediaDescription.Builder builder, Uri uri) {
            builder.setMediaUri(uri);
        }
    }

    public MediaDescriptionCompat() {
        throw null;
    }

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f1965a = str;
        this.f1966b = charSequence;
        this.f1967c = charSequence2;
        this.f1968d = charSequence3;
        this.f1969e = bitmap;
        this.f1970f = uri;
        this.f1971i = bundle;
        this.f1972p = uri2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MediaDescriptionCompat a(Object obj) {
        Uri uri;
        Bundle bundle;
        if (obj == null) {
            return null;
        }
        MediaDescription mediaDescription = (MediaDescription) obj;
        String g4 = b.g(mediaDescription);
        CharSequence i10 = b.i(mediaDescription);
        CharSequence h = b.h(mediaDescription);
        CharSequence c10 = b.c(mediaDescription);
        Bitmap e10 = b.e(mediaDescription);
        Uri f10 = b.f(mediaDescription);
        Bundle d5 = b.d(mediaDescription);
        if (d5 != null) {
            d5 = MediaSessionCompat.b(d5);
        }
        if (d5 != null) {
            uri = (Uri) d5.getParcelable("android.support.v4.media.description.MEDIA_URI");
        } else {
            uri = null;
        }
        if (uri != null) {
            if (d5.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && d5.size() == 2) {
                bundle = null;
                if (uri == null) {
                    uri = c.a(mediaDescription);
                }
                MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(g4, i10, h, c10, e10, f10, bundle, uri);
                mediaDescriptionCompat.f1973q = mediaDescription;
                return mediaDescriptionCompat;
            }
            d5.remove("android.support.v4.media.description.MEDIA_URI");
            d5.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
        }
        bundle = d5;
        if (uri == null) {
        }
        MediaDescriptionCompat mediaDescriptionCompat2 = new MediaDescriptionCompat(g4, i10, h, c10, e10, f10, bundle, uri);
        mediaDescriptionCompat2.f1973q = mediaDescription;
        return mediaDescriptionCompat2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f1966b) + ", " + ((Object) this.f1967c) + ", " + ((Object) this.f1968d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        MediaDescription mediaDescription = this.f1973q;
        if (mediaDescription == null) {
            MediaDescription.Builder b9 = b.b();
            b.n(b9, this.f1965a);
            b.p(b9, this.f1966b);
            b.o(b9, this.f1967c);
            b.j(b9, this.f1968d);
            b.l(b9, this.f1969e);
            b.m(b9, this.f1970f);
            b.k(b9, this.f1971i);
            c.b(b9, this.f1972p);
            mediaDescription = b.a(b9);
            this.f1973q = mediaDescription;
        }
        mediaDescription.writeToParcel(parcel, i10);
    }
}
