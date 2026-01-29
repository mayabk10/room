package com.example.room;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class UserAdapter extends ListAdapter<User, UserAdapter.UserViewHolder> {
    private List<User> users;
    public interface OnUserClickListener{
        void onUserClick(User user);
    }
    private OnUserClickListener onUserClickListener;
    public UserAdapter(List<User> users, OnUserClickListener onUserClickListener) {
        super(new DiffUtil.ItemCallback<User>() {
            @Override
            public boolean areItemsTheSame(@NonNull User oldItem, @NonNull User newItem) {
                return oldItem.getId()== newItem.getId();
            }

            @Override
            public boolean areContentsTheSame(@NonNull User oldItem, @NonNull User newItem) {
                return oldItem.getName().equals(newItem.getName())&& oldItem.getId()== newItem.getId();
            }
        });
        this.users = users;
        this.onUserClickListener = onUserClickListener;
    }
    public void setUsers(List<User> users) {
        this.users = users;
        submitList(users);
    }

    public List<User> getUsers() {
        return users;
    }

    public class UserViewHolder extends RecyclerView.ViewHolder {
        public TextView userId;
        public TextView userName;
        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            userId = itemView.findViewById(R.id.userId);
            userName = itemView.findViewById(R.id.userName);
        }
    }
        @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.user_item, parent, false);
            UserViewHolder userViewHolder = new UserViewHolder(view);
            view.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int adaptorPosition = userViewHolder.getAbsoluteAdapterPosition();
                    User user = users.get(adaptorPosition);
                    onUserClickListener.onUserClick(user);
                }
            });
            return  userViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        holder.userName.setText(users.get(position).getName());
        holder.userId.setText(String.valueOf(users.get(position).getId())) ;

    }

    @Override
    public int getItemCount() {
        return users.size();

    }
}
