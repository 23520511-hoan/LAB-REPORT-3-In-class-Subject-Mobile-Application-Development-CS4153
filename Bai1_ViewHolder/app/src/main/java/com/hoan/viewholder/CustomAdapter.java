package com.hoan.viewholder;

import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;

public class CustomAdapter extends ArrayAdapter<User> {
    private Context context;
    private int resource;
    private List<User> users;

    public CustomAdapter(Context context, int resource, List<User> users) {
        super(context, resource, users);
        this.context = context;
        this.resource = resource;
        this.users = users;
    }

    // KHAI BÁO VIEWHOLDER ĐÚNG YÊU CẦU ĐỀ BÀI
    private static class ViewHolder {
        ImageView iconUser;
        TextView txtUserInfo;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(resource, parent, false);
            holder = new ViewHolder();
            holder.iconUser = convertView.findViewById(R.id.iconUser);
            holder.txtUserInfo = convertView.findViewById(R.id.txtUserInfo);
            
            // Lưu holder vào view
            convertView.setTag(holder);
        } else {
            // Tái sử dụng view cũ
            holder = (ViewHolder) convertView.getTag();
        }

        User user = users.get(position);
        
        // Format text: Tên in đậm, chữ "from" bình thường giống hệt ảnh
        String formattedText = "<b>" + user.getName() + "</b> from " + user.getLocation();
        holder.txtUserInfo.setText(Html.fromHtml(formattedText));

        return convertView;
    }
}